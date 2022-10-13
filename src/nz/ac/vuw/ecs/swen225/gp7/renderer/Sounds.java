package nz.ac.vuw.ecs.swen225.gp7.renderer;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * Sounds is an enum containing all sound files.

 * @author Nathan Kaffes
 *
 *     Sounds contains the ability to load sounds and play them whenever
 *     loadSound loads the sound based on the name stored in the enum
 *     playSound loads the sound and then plays it from the start.
 */
public enum Sounds {
  PickUp, Open, Win, Lose;

  //store audio input and clip object in enum
  public AudioInputStream sound;
  private Clip clip = null;
  
  Sounds() {
    loadSound(this.name());
  }

  /**
   * loadSound loads the sounds based on name stored in enum.

   * @param name - String name  name is taken from the enum name() 
   *     and used to load the correct file.
   *     
   *     loadSound uses the name to load a wav file from the sounds directory
   *     and then loads it into an AudioInputStream, which can be run using the
   *     Clip API, this is done in playSound.
   */
  public void loadSound(String name) {
    try {
      //set sound to AudioInputStream attached to wav file with name passed through
      sound = AudioSystem
          .getAudioInputStream(this.getClass().getResource("sounds\\" + name + ".wav"));
    } catch (Exception e) {
      throw new Error(e);
    }
  }

  /**
   * playSound plays the sound stored in the enum, reloads it if clip is null.

   *     playSound uses the predefined AudioInputStream and Clip to run the sound file
   *     this is done using the Clip object opening the AudioInputStream and starting it.
   */
  public void playSound() {
    try {
      //checks if clip is loaded, if yes then retrieve clip, else close it
      if (clip != null) {
        clip.stop();
        //reset sound to start of stream
        sound.reset();
      } 
      //mark start of AudioInputStream to reset sound to when calling again
      sound.mark(Integer.MAX_VALUE);
      clip = AudioSystem.getClip();
      
      //play sound at start
      clip.open(sound);
      clip.start();

    } catch (Exception e) {
      throw new Error(e);
    }
  }
}
