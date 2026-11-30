package designpattern.Creational_Pattern;

class DatabaseConnection{
  private static DatabaseConnection instance;
  private DatabaseConnection(){
    System.out.println("Databse object created");
  }
  public static DatabaseConnection getInstance(){
    if(instance==null){
      instance=new DatabaseConnection();
    }
    return instance;
  }
}
public class SingletonPattern {
  public static void main(String[] args) {
    DatabaseConnection d1=DatabaseConnection.getInstance();
    DatabaseConnection d2=DatabaseConnection.getInstance();
    System.out.println(d1==d2);
  }
}
