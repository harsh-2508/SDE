package designpattern.Behavourial_Pattern;
// Command_Pattern-> is a behavioral design pattern that turns a request or action into a standalone object. turns every request into an object.
// 1.interface
interface Command{
  void execute();
  void undo();
}
// 2. receiver class
class Light{
  public void turnON(){
    System.out.println("Light is ON");
  }
  public void turnOFF(){
    System.out.println("Light is OFF");
  }
}
// 3. Concrete Class
//  3.1) ON COMMAND
class turnONCommand implements Command{
  private Light light;
  public turnONCommand(Light light){
    this.light=light;
  } 
  @Override 
  public void execute(){
    light.turnON();
  }
  @Override 
  public void undo(){
    light.turnOFF();
  }
}
// 3.2) OFF COMMAND
class turnOFFCommand implements Command{
  private Light light;
  public turnOFFCommand(Light light){
    this.light=light;
  }
  @Override 
  public void execute(){
    light.turnOFF();
  }
  @Override 
  public void undo(){
    light.turnON();
  }
}

// 4.Invoker
class RemoteControl{
  private Command command;
  public void setCommand(Command command){
    this.command=command;
  }
  public void pressButton(){
    if(command!=null){
    command.execute();
    }
  }
  public void undoButton(){
    if(command!=null){
      command.undo();
    }
  }
}

public class Command_Pattern {
  public static void main(String[] args) {
    Light light=new Light();
    Command onCommand=new turnONCommand(light);
    Command offCommand=new turnOFFCommand(light);

    RemoteControl remote=new RemoteControl();
    remote.setCommand(onCommand);                      
    remote.pressButton();
    remote.undoButton();

    remote.setCommand(offCommand);
    remote.pressButton();
    
  }
  
}
