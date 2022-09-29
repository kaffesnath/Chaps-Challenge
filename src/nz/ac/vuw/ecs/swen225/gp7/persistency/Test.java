package nz.ac.vuw.ecs.swen225.gp7.persistency;

public class Test {
    
    public static void main(String[] args){
        try {
            FileManager.loadGame("C:\\Users\\brian\\OneDrive - Victoria University of Wellington - STUDENT\\2022\\tri_2\\swen_225\\group_project\\chaps-challenge\\src\\levels\\level_1.xml");
        } catch (GameNotLoadedException e){
            System.out.println("failed");
        }
    }
}
