
package nz.ac.vuw.ecs.swen225.gp7.recorder;
import java.io.FileWriter;

import java.io.File;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.TransformerException;


import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import org.w3c.dom.Node;

import nz.ac.vuw.ecs.swen225.gp7.app.*;
import nz.ac.vuw.ecs.swen225.gp7.persistency.*;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Record {
	
	
	/**
	 * Creates a local variable which counts the amount of pings that happened
	 * Creates an arraylist which stores a Pair of integer values and moves.
	 * This is to keep track of the distance inbetween each move, aswell as the order in which they came in.
	 */
	int pings = 0; 
	int steps = -1;
	double replaySpeed = 1;
	String level = "";
	Game g = new Game();
	//int steps = 0;
	private ArrayList<AbstractMap.SimpleEntry<Integer, Integer>> moves = new ArrayList<>();
	

	/**
	 * Ping is going to be called by app in every ping of app. 
	 * This means for every time the app updates, a value will be added to move with it's corrosponding ping number.
	 * Because we know the number of seconds in a game, so it will on
	 */
	
	public void ping(String stringMove) {
		int move = 0;
		switch(stringMove) {
			case "Up": move = KeyEvent.VK_W;
		}
		switch(stringMove) {
		case "Left": move = KeyEvent.VK_A;
		}
		switch(stringMove) {
		case "Right": move = KeyEvent.VK_S;
		}
		switch(stringMove) {
		case "Down": move = KeyEvent.VK_D;
		}
		AbstractMap.SimpleEntry<Integer,Integer> pair = new AbstractMap.SimpleEntry<Integer, Integer>(pings++,move);
		moves.add(pair);
	}
	
	/**
	 * Provides an option for app to use to create a record instance and reset recorder when a game starts.
	 */
	
	public Record(){
		reset();
		
	}
	
	public void reset() {
		pings = 0;
		steps = -1;
		replaySpeed = 1;
		moves.clear();
	}
	
	/**
	 * Allows the user to set the level that they want to run the replay on
	 */
	
	public void setLevel(String level) {
		//Make a game obect, call keypressed via that
		this.level = level;
		
	}
	
	public void startGame(Game g) {
		g.loadGame(level);
		
	}
	
	
	/**
	 * Allows the user to run the game step by step.
	 * Every time the user hits the button, app calls the step by step method which will run the next value in the list
	 */
	
	public void StepByStep() {
		steps++;
		Integer key = moves.get(steps).getValue();
		Keys keys = g.getKeys();
		
		keys.keyPressed(key);
		// TODO
		try {
			Thread.sleep((long) (0.5*(moves.get(steps).getKey() - moves.get(steps-1).getKey())));
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        keys.keyReleased(key);

	}

	
	/**
	 * App calls this method with the selected replay speed from the user
	 */
	
	public void setReplaySpeed(double d) {
		replaySpeed = d;
	}
	
	/**
	 * Allows the user to run the game back automatically
	 * App calls this method once, and if they adjust the replay speed using setReplaySpeed, it will be altered accordingly.
	 */
	
	public void Automatic() {
		Keys keys = g.getKeys();
		while(steps++ <= moves.size()) {
			
			Integer key = moves.get(steps).getValue();
			keys.keyPressed(key);
			try {
				Thread.sleep((long) (((moves.get(steps).getKey() - moves.get(steps-1).getKey())/2) /replaySpeed));
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            keys.keyReleased(key);
            try {
				Thread.sleep((long) (((moves.get(steps).getKey() - moves.get(steps-1).getKey())/2) /replaySpeed));
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	
	/**
	 *  This method is for resuming a save file and continue recording when a saved file of an unfinished game beigins being run again
	 */
	
	public void LoadFromXML(String file) {
		
		//moves
		try {
			/**
			 *  Grab the file for the unfinished game from recorded files
			 */
			File unfinishedReplay = new File(file);
			Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(unfinishedReplay);
			NodeList moveList = doc.getElementsByTagName("pair");
			pings = moveList.getLength();	
			/**
			 *  Runs through the xml file, and adds all the values back to the moves arrayList
			 */
			
			Node levelNode = (Node) doc.getElementsByTagName("level");
			
			Element levelElement = (Element) levelNode;
			
			level = levelElement.getElementsByTagName("level").item(0).getTextContent();
			
			for(int i = 0; i<pings; i++) {
				Node moveNode = moveList.item(i);
				
				if (moveNode.getNodeType() == Node.ELEMENT_NODE){
					
					Element moveElement = (Element) moveNode;
	
					try{
						int ping = Integer.parseInt(moveElement.getElementsByTagName("text").item(0).getTextContent());
						int moveInt = Integer.parseInt(moveElement.getElementsByTagName("move").item(0).getTextContent());
						
						AbstractMap.SimpleEntry<Integer,Integer> pair = new AbstractMap.SimpleEntry<Integer, Integer>(ping,moveInt);
						moves.add(pair);
					}
					catch (NumberFormatException e){
			            e.printStackTrace();
			        }
				}
			}
			
		}
		catch (IOException | SAXException | ParserConfigurationException e) {

            e.printStackTrace();
        }
		
		//pings = value;
		
	}
	
	/**
	 *  Grabs the filepath and filename that app wants to write to, and writes an xml file with all of the information
	 */

	public void RecordToXML(String file) throws ParserConfigurationException, TransformerException {
		Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
		
		Element rootElement = doc.createElement("moves");
		
		Element levelElement = doc.createElement("level");
		levelElement.appendChild(doc.createTextNode(String.valueOf(level)));
		
		for(AbstractMap.SimpleEntry<Integer, Integer> pair : moves) {
			
			/**
			 *	Ensures that a move has been registered if it is going to be saved. This will save space, as we can work out based off the ping number how long to wait
			 */
			if(!(pair.getValue() == 0)){

				Element pairElement = doc.createElement("pair");
				Element timeElement = doc.createElement("time");
				Element moveElement = doc.createElement("move");
	
				timeElement.appendChild(doc.createTextNode(String.valueOf(pair.getKey())));
				moveElement.appendChild(doc.createTextNode(String.valueOf(pair.getValue())));
				
				pairElement.appendChild(timeElement);
				pairElement.appendChild(moveElement);
				rootElement.appendChild(pairElement);
			}
			
		}
		doc.appendChild(rootElement);	
		
		/**
		 *	Formats the xml so that it is nice to read
		 */
        Transformer transfromer = TransformerFactory.newInstance().newTransformer();
        transfromer.setOutputProperty(OutputKeys.INDENT, "yes");

        DOMSource source = new DOMSource(doc);
        try {
        	/**
    		 *	Sets the location and name of the xml file
    		 */
            FileWriter fos = new FileWriter(file + ".xml");
            StreamResult result = new StreamResult(fos);
            transfromer.transform(source, result);

        } catch (IOException | TransformerException e) {

            e.printStackTrace();
        }
	}
	
}

