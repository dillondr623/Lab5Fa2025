import java.util.Scanner;
/**
 * This application calculates the distance an object travels in a
 * given time of seconds specified by the user, then displays the 
 * data in a formatted table.
 * @author Dillon Roberto, droberto@student.sdccd.edu
 * @since 10/5/2025
 * @version v1.0
 */

public class FallingDistance {
    /** Acceleration due to gravity in m/s^2. */
    public static final double ACCELERATION = 9.8;
    
    /**
     * This is the start of the program. First, it prompts the user
     * for total seconds in distance calculation, sets the table, 
     * and calls the method for each second to output distance.
     */
    public static void main(String[] args) {
        //allows storage of number of times user wants to input
        int numberOfTimes;
        
        Scanner input = new Scanner(System.in);
        
        //prompts user for number of time inputs
        System.out.print("Please enter how many seconds " + 
                         "to compute: ");
        //sets number of times
        numberOfTimes = input.nextInt();
        
        //sets format of the table header
        System.out.println("\nTime(secs)   Distance(m)");
        System.out.println("==========   ============");
        
        //starts distance calculation at 1 and ends at user input
        for(int i = 1; i <= numberOfTimes; i++) {
            //sets width of 13 characters and left aligns integers
            System.out.printf("%-13d", i);
            //ensures 0.0 format and ends with '\n'
            System.out.printf("%.1f%n", getDistance(i));
        }
    }

    /**
     * Calculates the distance an object falls after a given number
     * of seconds.
     * 
     * Formula: distance = 0.5 * g * t^2
     * 
     * @param timeInput the number of seconds
     * @return the falling distance in meters
     */
    public static double getDistance(int timeInput) {
        //allows for storage of resulting distance
        double distance;
        //time squared
        double t_2 = Math.pow(timeInput, 2.0);
        //gravitational constant set to 9.8 m/s^2
        final double g = ACCELERATION;
        
        //per referenced formula
        distance = 0.5 * g * t_2;
        
        //outputs a double type distance for use
        return (distance);
    }
}