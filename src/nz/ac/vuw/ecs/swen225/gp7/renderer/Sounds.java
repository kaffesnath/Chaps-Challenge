package nz.ac.vuw.ecs.swen225.gp7.renderer;
import javax.sound.sampled.*;

public enum Sounds {
	KeyGet, LockOpen, Walk, CoinGet, ExitOpen, Win, Lose;
	
	public AudioInputStream sound;
	
	Sounds(){
		loadSound(this.name());
	}
	
	public void loadSound(String name) {
		try {
			sound = AudioSystem.getAudioInputStream(this.getClass().getResource("sounds\\" + name + ".wav"));
		} catch(Exception e) {e.printStackTrace();}
	}
	
	public void playSound() {
		try {
			Clip clip = AudioSystem.getClip();
			clip.open(sound);
			clip.start();
		} catch (Exception e) {e.printStackTrace();}
	}
}
