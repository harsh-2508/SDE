package OOPs;

public class BorrowRecord {
  private User user;
  private Book book;
  private boolean active;

  public BorrowRecord(User user,Book book){
    this.user=user;
    this.book=book;
    this.active=true;
  }

  public User getUser(){
    return user;
  }
  public Book getBook(){
    return book;
  }
  public boolean isActive(){
    return active;
  }
  public void closedRecord(){
   active=false;
  }
  
  
}
