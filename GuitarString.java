import java.util.*;
/**
 * The GuitarString class simulates a vibrating guitar string of a given frequency.
 * It uses a ring buffer to represent the string and provides methods to pluck the string,
 * advance the simulation by one time step, and get the current sample from the string.
 * @author Adriano Perez
 */
public class GuitarString{
    /**
     * A queue representing the ring buffer for storing sound samples.
     */
   Queue <Double> ringbuffer;
   
     /**
     * The size of the ring buffer.
     */
   int size;
   
     /**
     * The energy decay factor for the string.
     */
   double decay;
   
     /**
     * Constructs a GuitarString object of the given frequency.
     * @param the frequency of the string
     * @throws IllegalArgumentException if the frequency is less than or equal to zero
     * or if the ring buffer size would be less than 2
     */
   public GuitarString(double frequency){
      ringbuffer = new LinkedList<Double>();
      
      if ( frequency <= 0){ throw new IllegalArgumentException();}
      
      size = Math.round((float)(StdAudio.SAMPLE_RATE/frequency));
      
      if (size <2 ) throw new IllegalArgumentException();
      for (int i=0 ; i< size; i++){
         ringbuffer.add(0.0);
      }
   }
   
    /**
     * Constructs a GuitarString object and initializes it with the given array.
     * @param init the array to initialize the ring buffer with
     * @throws IllegalArgumentException if the array length is less than 2
     */
   public GuitarString (double[] init) {
      ringbuffer = new LinkedList<>();
      if (init.length < 2) {
         throw new IllegalArgumentException();
      }
     
      size = init.length;
     
      for (int i = 0; i < size; i++) {
         ringbuffer.add(init[i]);
      }
   }
   
    /**
     * Replaces the buffer with white noise by plucking the string.
     */

   public void pluck(){
      Random rand = new Random();
      for (int i=0; i<size; i++){
         double pluck = rand.nextDouble()- 0.5;
         ringbuffer.remove();
         ringbuffer.add(pluck);
      }
   }
     /**
     * Advances the simulation by one time step.
     */
   public void tic(){
      decay=0.996;
      double tic = (((ringbuffer.remove() + ringbuffer.peek()) /2) * decay);
      ringbuffer.add(tic);
   }
     /**
     * Returns the current sample from the string.
     * @return the current sample
     */
   public double sample(){
      return ringbuffer.peek();
   }
}