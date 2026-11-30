package OOPs;

public class Student extends User {
  public Student(String userId,String name){
    super(userId,name);
  }

  @Override 
  public int getBorrowLimit(){
    return 3;
  }
  @Override 
  public String getRole(){
    return "Student";
  }
  
}
