package solid_principle;

public class ReceiptGenerator {

  public void generateReceipt(double amount){
    System.out.println("----Receipt----");
    System.out.println("Total amount: "+amount);
    System.out.println("----Payment Successful----");
    System.out.println("---------------------------");
  }
  // This class has only one responsibility: generating receipts.
  // This demonstrates Single Responsibility Principle (SRP).
  
}
