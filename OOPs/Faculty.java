package OOPs;

public class Faculty extends User{
  public Faculty(String userId,String name){
    super(userId,name);
  }

  @Override 
  public int getBorrowLimit(){
    return 6;
  }
  public String getRole(){
    return "Faculty";
  }
}
