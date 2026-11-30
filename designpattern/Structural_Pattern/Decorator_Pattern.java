package designpattern.Structural_Pattern;

//  decorator pattern help use to add extra functionality to an object without changing the code

// component interface 
interface Coffee{
   String getDescription();
   int getCost();
}
//  concrete class
class SimpleCoffee implements Coffee{
  @Override 
  public String getDescription(){
    return "Simple Coffee";
  }
  @Override
  public int getCost(){
    return 100;
  }
}

// base decorator 
abstract  class CoffeeDecorator implements Coffee{
  protected Coffee coffee;
  public CoffeeDecorator(Coffee coffee){
    this.coffee=coffee;
  }
}

class MilkDecorator extends CoffeeDecorator{
  public MilkDecorator(Coffee coffee){
    super(coffee);
  }
  @Override
  public String getDescription(){
    return coffee.getDescription()+",Milk";
  }
  @Override 
  public int getCost(){
    return coffee.getCost()+10;
  }
}

class SugarDecorator extends CoffeeDecorator{
  public SugarDecorator(Coffee coffee){
    super(coffee);
  }
  @Override 
  public String getDescription(){
    return coffee.getDescription()+",Sugar";
  }
  @Override 
  public int getCost(){
    return coffee.getCost()+5;
  }
}



public class Decorator_Pattern {
  
  public static void main(String[] args) {
    Coffee coffee=new SimpleCoffee();
    coffee=new SugarDecorator(coffee);
    coffee=new MilkDecorator(coffee);
    System.out.println(coffee.getCost());
    System.out.println(coffee.getDescription());
    
    
  }
}
