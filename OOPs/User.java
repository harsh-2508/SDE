package OOPs;

// abstract User class

public abstract class User {
  private String userId;
  private String name;

  private static int totalUsers=0;

  public User(String userId,String name){
    this.userId=userId;
    this.name=name;
    totalUsers++;

  }

  public String getUserId(){
    return userId;
  }
  public String getName(){
    return name;
  }

  // Abstract method
  public abstract int getBorrowLimit();
  public abstract String getRole();

  // Static method
  public static int getTotalUsers(){
    return totalUsers;
  }

  public void displayDetails(){
     System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        System.out.println("Borrow Limit: " + getBorrowLimit());
  }
  
}
