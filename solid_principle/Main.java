package solid_principle;

public class Main {
  public static void main(String[] args) {
    double amount=5000;

  // upi payment
  PaymentMethod upi=new UpiPayment();
  CheckoutService checkout1=new CheckoutService(upi);
  checkout1.checkout(amount);

  // credit card payment
  PaymentMethod cc=new CreditCardPayment();
  CheckoutService checkout2=new CheckoutService(cc);
  checkout2.checkout(amount);

  // Generate Receipt
  ReceiptGenerator receipt=new ReceiptGenerator();
  receipt.generateReceipt(amount);
  }

}
