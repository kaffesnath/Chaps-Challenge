package nz.ac.vuw.ecs.swen225.gp7.renderer;
import javax.sound.sampled.*;

public enum Sounds {
	PickUp, Open, Win, Lose;
	
	public AudioInputStream sound;
	private static Clip clip = null;
	
	Sounds(){
	}
	
	public void loadSound(String name) {
		try {
			sound = AudioSystem.getAudioInputStream(this.getClass().getResource("sounds\\" + name + ".wav"));
		} catch(Exception e) {throw new Error(e);}
	}
	
	public void playSound() {
		try {
			if(clip == null) {clip = AudioSystem.getClip();}
			else {
				clip.close();}
			loadSound(this.name());
			clip.open(sound);
			clip.setFramePosition(0);
			clip.start();
			
		} catch (Exception e) {throw new Error(e);}
	}
}
