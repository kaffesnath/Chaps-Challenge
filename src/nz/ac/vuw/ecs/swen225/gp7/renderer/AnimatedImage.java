package nz.ac.vuw.ecs.swen225.gp7.renderer;

public class AnimatedImage extends Images{
	
	AnimatedImage(String name) {
		super(name + decideFrame());
	}
	
	public static String decideFrame() {
		return "";
	}
}
