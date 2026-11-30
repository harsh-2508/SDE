package designpattern.Behavourial_Pattern;

import java.util.ArrayList;
import java.util.List;;


// Observer Pattern-> establishes one-to-many relationship between objects
// Problem-> creator uploads a video: A,B,C gets notification.Instead of notifying each person manually,we use observer pattern.

// interface
interface Subscriber{
  void update(String videoTitle);
}

//concrete classes
class User implements Subscriber{
  private String name;
  public User(String name){
    this.name=name;
  }
  @Override 
  public void update(String videoTitle){
    System.out.println(name+" received notification: "+videoTitle);
  }
}

// Subject class
class Channel{
  private List<Subscriber> subscribers=new ArrayList<>();

  public void subscribe(Subscriber subscriber){
    subscribers.add(subscriber);
  }
  public void unsubscribe(Subscriber subscriber){
    subscribers.remove(subscriber);
  }
  public void notifySubscriber(String videoTitle){
    for(Subscriber subscriber:subscribers){
      subscriber.update(videoTitle);
    }
  }
  public void uploadVideo(String videoTitle){
    System.out.println("Uploading video...");
    notifySubscriber(videoTitle);
  }
}
public class Observer_Pattern {
  public static void main(String[] args) {
    Channel channel=new Channel();
  User user1=new User("Harsh");
  User user2=new User("Ved");
  channel.subscribe(user1);
  channel.subscribe(user2);
  channel.uploadVideo("Hyrox in GOA");
  }

  
}
