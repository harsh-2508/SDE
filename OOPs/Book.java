package OOPs;

public class Book implements BorrowAble  {

  private String isbn;
  private String title;
  private String author;
  private boolean available;

  //Constructor
  public Book(String isbn,String title,String author){
    this.isbn=isbn;
    this.title=title;
    this.author=author;
    this.available=true;
  }

  //getter
  public String getIsbn(){
    return isbn;
  }
  public String getTitle(){
    return title;
  }
  public String getAuthor(){
    return author;
  }
  public boolean isAvailable(){
    return available;
  }

  //implementing interface methods
  @Override 
  public boolean borrow(){
    if(available){
      available=false;
      return true;
    }
    return false;
  }

  @Override 
  public void returnBook(){
    available=true;
  }


  @Override 
  public String toString(){
    return title+" by "+author+" | available: "+available;
  }

}
