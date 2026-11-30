package designpattern.Structural_Pattern;
// common interface
interface MediaPlayer{
  void play(String filename);
}
// PLAYER
class VLC_Player{
  public void playVLC(String filename){
    System.out.println(filename);
  }
}
class MP3_Player{
  public void play_MP3(String filename){
    System.out.println(filename);
  }
}

//Adapter
class VLC_Adapter implements  MediaPlayer{
  private VLC_Player vlcPlayer;
  public VLC_Adapter(){
    vlcPlayer=new VLC_Player();
  }
  @Override 
  public void play(String filename){
    vlcPlayer.playVLC("Playing dhurandar on vlc media player ltd. :"+filename);
  }
}
class MP3_Adapter implements MediaPlayer{
  private MP3_Player mp3=new MP3_Player();
  @Override 
  public void play(String filename){
    mp3.play_MP3(filename);
  }
}
public class Adapter_Pattern {
  public static void main(String[] args) {
    MediaPlayer player;
    player=new VLC_Adapter();
    player.play("DHURANDHAR BY VLC MEDIA PLAYER");
    player=new MP3_Adapter();
    player.play("dhurandhar by MP3_Player");
    
  }
}
