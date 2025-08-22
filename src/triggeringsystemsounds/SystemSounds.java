package triggeringsystemsounds;

import java.io.IOException;

/**
 *
 * @author elisha
 */
public class SystemSounds {
//    Base folder where system sounds live
    private static final String SOUND_DIR = "/usr/share/sounds/freedesktop/stereo/";
    
//    Play any sound by filename
    private static void play(String filename) {        
        try {
            String command  = "paplay " + SOUND_DIR + filename;
            Runtime.getRuntime().exec(command);
        } catch (IOException ex) {
            System.getLogger(SystemSounds.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
//    Common system sounds
    public static void playError() {
        play("dialog-error.oga");
    }
    
    public static void playInfo() {
        play("dialog-information.oga");
    }
    
    public static void playWarning() {
        play("dialog-warning.oga");
    }
    
    public static void playComplete(){
        play("complete.oga");
    }
    
    public static void playBell() {
        play("bell.oga");
    }
}
