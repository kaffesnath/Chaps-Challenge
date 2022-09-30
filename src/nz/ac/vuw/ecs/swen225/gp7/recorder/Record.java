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
import nz.ac.vuw.ecs.swen225.gp7.domain.Direction;
import nz.ac.vuw.ecs.swen225.gp7.persistency.*;

public class Record {
	
	/**
	 * Creates a local variable which counts the ammount of pings that happened
	 * Creates an arraylist which stores a Pair of interger values and moves.
	 * This is to keep track of the distance inbetween each move, aswell as the order in which they came in.
	 */
	int pings = 0; 
	ArrayList<AbstractMap.SimpleEntry<Integer, String>> moves = new ArrayList<>();
	
	/**
	 * Ping is going to be called by app in every ping of app. 
	 * This means for every time the app updates, a value will be added to move with it's corrosponding ping number.
	 * Because we know the number of seconds in a game, so it will on
	 */
	
	public void ping(String move) {
		AbstractMap.SimpleEntry<Integer,String> pair = new AbstractMap.SimpleEntry<Integer, String>(pings++,move);
		moves.add(pair);
	}
	
	/**
	 * Provides an option for app to use to reset recorder when a game starts.
	 */
	
	public void reset() {
		moves.clear();
		pings = 0;
	}
	
	
	/**
	 *  This method is for resuming a save file and continue recording when a saved file of an unfinished game beigins being run again
	 */
	
	public void resume(String file) {
		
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
			for(int i = 0; i<pings; i++) {
				Node moveNode = moveList.item(i);
				
				if (moveNode.getNodeType() == Node.ELEMENT_NODE){
					
					Element moveElement = (Element) moveNode;
	
					try{
						int ping = Integer.parseInt(moveElement.getElementsByTagName("text").item(0).getTextContent());
						String moveText = moveElement.getElementsByTagName("move").item(0).getTextContent();
						
						AbstractMap.SimpleEntry<Integer,String> pair = new AbstractMap.SimpleEntry<Integer, String>(ping,moveText);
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

	public void RecordToXML(String filepath, String fileName) throws ParserConfigurationException, TransformerException {
		Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
		
		Element rootElement = doc.createElement("moves");
		
		for(AbstractMap.SimpleEntry<Integer, String> pair : moves) {
			
			/**
			 *	Ensures that a move has been registered if it is going to be saved. This will save space, as we can work out based off the ping number how long to wait
			 */
			if(!pair.getValue().equals("None")){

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
            FileWriter fos = new FileWriter(filepath + "./" + fileName + ".xml");
            StreamResult result = new StreamResult(fos);
            transfromer.transform(source, result);

        } catch (IOException e) {

            e.printStackTrace();
        }
	}
	
}