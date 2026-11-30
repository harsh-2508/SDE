package solid_principle;

public class UpiPayment implements PaymentMethod {

  @Override 
  public void pay(double amount){
    System.out.println("Paid Rs."+amount+" using UPI.");
  }
  
}
