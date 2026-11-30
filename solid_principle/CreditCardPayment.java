package solid_principle;

public class CreditCardPayment implements PaymentMethod,RefundablePayment {
  @Override 
  public void pay(double amount){
    System.out.println("Paid Rs. "+amount+" using Credit Card");
  }

  @Override 
  public void refund(double amount){
    System.out.println("Refunded Rs. "+amount+" to Credit Card");
  }

  // Why separate interfaces?

  // UPI doesn't necessarily support the same refund functionality through our application, so we don't force every payment implementation to implement refund().

  // This demonstrates Interface Segregation Principle (ISP).
  
}
