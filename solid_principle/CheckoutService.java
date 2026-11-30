package solid_principle;

public class CheckoutService {
  private PaymentMethod paymentMethod;

  public CheckoutService(PaymentMethod paymentMethod){
    this.paymentMethod=paymentMethod;
  }

  public void checkout(double amount){
    paymentMethod.pay(amount);
  }
  
//   Notice something important:
// We are accepting PaymentMethod, not UpiPayment or CreditCardPayment.
// This is Dependency Inversion (DIP).
  
}
