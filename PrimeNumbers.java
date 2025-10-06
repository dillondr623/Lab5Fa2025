import java.util.Scanner;
/**
 * This application checks whether a user-entered integer is a
 * prime number, starting with the first prime number: 2. It can be
 * reused as many times as the user needs to complete checks.
 * @author Dillon Roberto, droberto@student.sdccd.edu
 * @since 9/28/2025
 * @version v1.0
 */

public class PrimeNumbers {
    /**
     * Start of application. This is where user inputs a number,
     * and where the results are printed to the console.
     */
    public static void main(String[] args) {
        int testNumber;                   //storage of test number
        String loopAgain;                 //storage of repeat var
        boolean testResult;               //storage of result
        
        Scanner input = new Scanner(System.in);
        
        //allow at least one iteration to be performed
        do {
            //prompts user for number to test
            System.out.print("Enter a whole number >2 " +
                             "to test if prime: ");
            
            //sets test number
            testNumber = input.nextInt();
            
            //calls method to determine result of prime test
            testResult = isNumPrime(testNumber);
            
            if (testResult == false) {
                System.out.println(testNumber + " is not prime");
            } else {
                System.out.println(testNumber + " is prime");
            }
            
            //prompts user if they want to test another number
            System.out.print("Enter yes to test another number, " + 
                             "no to quit. ");
            loopAgain = input.next();
            
        //if any yes is input, loops back to beginning    
        } while (loopAgain.equalsIgnoreCase("yes"));
    }
    
    /**
     * To check if prime, a number must have only two factors:
     * 1 and itself, and not be divisible by any number up to
     * the square root of itself.
     * 
     * @param testNumber the number to check
     * @return true if the number is prime, false otherwise
     */
    public static boolean isNumPrime (int testNumber) {
        //default condition
        boolean isPrime = true;
        
        //tests whether a given number is prime.
        for (int i = 2; i <= Math.sqrt(testNumber); i++) {
            if (testNumber % i == 0) {
                isPrime = false;     //prime test failed
                return(isPrime);     //returns false
            }
        }
        return (isPrime);            //prime test passed
    }
}