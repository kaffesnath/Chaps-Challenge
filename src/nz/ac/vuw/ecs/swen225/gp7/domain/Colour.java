package nz.ac.vuw.ecs.swen225.gp7.domain;

/**
 * 
 * Enum representing the colour of keys and doors of the game
 * 
 * @author collinnath1
 *
 */
public enum Colour {
	Red("R"),
	Green("G"),
	Yellow("Y"),
	Blue("B");

	private final String text;
	
	Colour(String string) {
		this.text = string;
	}
	
    public String toString() {
        return text;
    }
}
