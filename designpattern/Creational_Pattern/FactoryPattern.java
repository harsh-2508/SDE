package designpattern.Creational_Pattern;

interface Notification{
  void send();
}

class EmailNotification implements Notification{
  @Override 
  public void send(){
    System.out.println("Sending Email");
  }
}

class SMSNotification implements Notification{
  @Override 
  public void send(){
    System.out.println("Sending SMS");
  }
}

class NotificationFactory{
  public static Notification createNotification(String type){
    if(type.equalsIgnoreCase("email")){
      return new EmailNotification();
    }
    if(type.equalsIgnoreCase("SMS")){
      return new SMSNotification();
    }

    throw new IllegalArgumentException("Invalid type");
  }
}

public class FactoryPattern {

  public static void main(String[] args) {
    Notification notification=NotificationFactory.createNotification("email");
  notification.send();
    
  }
  
  
}
