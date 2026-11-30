package designpattern.Structural_Pattern;

//  interface
interface Image{
  void display();
}
//real object
class RealImage implements Image{
  private String filename;
  public RealImage(String filename){
    this.filename=filename;
    loadFromDisk();
  }
  public void loadFromDisk(){
    System.out.println("Loading image from disk...");
  }
  @Override 
  public void display(){
    System.out.println("Display "+filename);
  }
}
// Proxy object 
class ProxyImage implements Image{
  private RealImage realImage;
  private String filename;
  public ProxyImage(String filename){
    this.filename=filename;
  }
  @Override 
  public void display(){
    if(realImage==null){
      realImage=new RealImage(filename);
    }
    realImage.display();
  }
}

//  provides a placeholder object that controls access to the real object 
public class Proxy_Pattern { 
  public static void main(String[] args) {
  Image image=new ProxyImage("bengaluru");
  image.display();
  }  
  
}
