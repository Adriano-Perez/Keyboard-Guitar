import java.util.*;
// skeleton version of the class

/**
 * The Guitar37 class represents a guitar with 37 different strings, each
 * corresponding to a specific frequency. It implements the Guitar interface,
 * providing methods to play notes, pluck strings, get sound samples, and advance time.
 * @author Adriano Perez
 */
public class Guitar37 implements Guitar{

   GuitarString[] strings;/** declases array outside the mehtods so it can be implemented across methods */
   
   public static final String KEYBOARD =
      "q2we4r5ty7u8i9op-[=zxdcfvgbnjmk,.;/' ";  /** keyboard layout*/
      
   int time; /**declares time as int, which is measured in tics */ 
      
     /**
     * Constructs a Guitar37 object with 37 strings, each initialized to the appropriate frequency.
     */   
     
   public Guitar37(){
      strings = new GuitarString [37]; 
     
      for (int i = 0; i < 37; i++){
         double frequency = 440.0 * Math.pow(2,(i-24)/12.0); 
         strings[i] = new GuitarString(frequency); 
      }
      time = 0; 
   }
   
     /**
     * Plays a note corresponding to the given pitch. 
     * @param pitch of the note to be played
     */
   public void playNote(int pitch){
      int index = pitch + 24; 
      if (index >= 0 && index < 37) 
         strings[index].pluck(); 
   }
   
     /**
     * Checks if the guitar has a string corresponding to the given key.
     * @param key the key to be checked
     * @return true if the guitar has a string for the key, false otherwise
     */  
   public boolean hasString(char key){
      return KEYBOARD.indexOf(key) != -1; 
   }
     /**
     * Plucks the string corresponding to the given key.
     * @param thekey corresponding to the string to be plucked
     * @throws IllegalArgumentException if the key is not a valid string key
     */
   public void pluck(char key){
      int index = KEYBOARD.indexOf(key); 
      if (index == -1)
      {
         throw new IllegalArgumentException();
      }
      strings[index].pluck(); 
   }
     /**
     * Returns the sum of the current samples from all the strings. 
     * @return the sum of the samples
     */
   public double sample(){
      double sum = 0.0; 
      for(GuitarString string : strings){ 
         sum += string.sample(); 
      }
      return sum; 
   }
     /**
     * Advances the simulation by one tic.
     */
   public void tic(){
      for (GuitarString string : strings) {
         string.tic(); 
      }
      
      time++; 
   }
    /**
     * Returns the current time in the number of tics. 
     * @return the current time
     */
   public int time(){
      return time; 
   }

}
