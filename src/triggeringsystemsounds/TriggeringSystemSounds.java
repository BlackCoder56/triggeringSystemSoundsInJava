package triggeringsystemsounds;

//  My project class definition

public class TriggeringSystemSounds {
//   Main method
    public static void main(String[] args) throws InterruptedException {
      SystemSounds.playError();
      Thread.sleep(1000);
      
      SystemSounds.playInfo();
      Thread.sleep(1000);
      
      SystemSounds.playWarning();
      Thread.sleep(1000);
      
      SystemSounds.playComplete();
      Thread.sleep(1000);
      
      SystemSounds.playBell();
    }    
}
