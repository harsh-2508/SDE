package designpattern.Behavourial_Pattern;

// Behavioural pattern -> deals with the communication between object and classes

// A) Strategy pattern -> allows us to switch algorithms at runtime.
  // ex.-) suppose we are building google maps.users can travel by Car,Bike,Walking. so algorithm changes based on the mode of transport and project a map

interface RouteStrategy{
  void findRoute();
}
class Bike implements  RouteStrategy{
  @Override 
  public void findRoute(){
    System.out.println("Bike route finding");
  }
}
class Car implements RouteStrategy{
  @Override 
  public void findRoute(){
    System.out.println("Car route finding");
  }
}

class Navigator{
  private RouteStrategy strategy;
  public Navigator(RouteStrategy strategy){
    this.strategy=strategy;
  }
  public void navigate(){
    strategy.findRoute();
  }
}

public class Strategy_Pattern {
  public static void main(String[] args) {
    Navigator navigator=new Navigator(new Bike());
  navigator.navigate();
  }


}
