package OOPs;

import java.util.List;
import java.util.ArrayList;

// this is going to be main project logic
public class Library {
  private static final String LIBRARY_NAME="Central Library";
  
  private final List<Book> books;
  private final List<User> users;

  // Library manages the lifecycle of borrow records
  private final List<BorrowRecord> records;

  public Library(){
    books=new ArrayList<>();
    users=new ArrayList<>();
    records=new ArrayList<>();
  }

  // add a book
  public void addBook(Book book){
    books.add(book);
  }
  // Register a user
  public void registerUser(User user){
    users.add(user);
  }

  // Method Overloading - Version 1
  public void borrowBook(String userId,String isbn){
    User user=findUser(userId);
    Book book=findBook(isbn);
    if(user==null || book==null){
      System.out.println("User or Book not found");
      return;
    }
    borrowBook(userId, isbn);
  }

  // Method Overloading - Version 2
  public void borrowBook(User user,Book book){
    if(!users.contains(user) || !books.contains(book)){
      System.out.println("User or book not registered!");
    }
    int borrowCount=0;
    for(BorrowRecord record:records){
      if(record.getUser()==user && record.isActive()){
        borrowCount++;
      }
    }
    if(borrowCount>=user.getBorrowLimit()){
      System.out.println("Borrowing limit reached!");
      return;
    }

    if(book.borrow()){
      BorrowRecord record=new BorrowRecord(user, book);
      records.add(record);

      System.out.println(
      user.getName()+" borrowed "+book.getTitle()
    );

    }
    else{
      System.out.println("Book is not available");
    }
  }

   // Return a book
  public void returnBook(String userId,String isbn){
    for(BorrowRecord record:records){
      if(record.getUser().getUserId().equals(userId)
        && record.getBook().getIsbn().equals(isbn)
        && record.isActive()
      ){
        record.getBook().returnBook();
        record.closedRecord();

        System.out.println("Book returned successfully!");
        return;
      }
    }
    System.out.println("Active borrowing record not found!");
  }

   //find a user
  private User findUser(String userId){
    for(User user:users){
      if(user.getUserId().equals(userId)){
        return user;
      }
    }
    return null;
  }

  // find a book
  private Book findBook(String isbn){
    for(Book book:books){
      if(book.getIsbn().equals(isbn)){
        return book;
      }
    }
    return null;
  }

  //display all book
  public void displayBook(){
    System.out.println("\n--- BOOK COLLECTION ---\"");
    for(Book book:books){
      System.out.println(book);
    }
  }

  //Display users
  public void displayUsers(){
    System.out.println("\n--- RegisteredUser ---");
    for(User user:users){
      // Runtime polymorphism
      user.displayDetails();
      System.out.println();
    }
  }

  public void displayLibraryName(){
    System.out.println(LIBRARY_NAME);
  }


}
