import java.util.Scanner;
import java.io.*;
/**
 * This application processes input grade data from an input file\
 * and generates the counts of As, Bs, Cs, Ds, and Fs, min/max 
 * scores, and avg information to an output file.
 * If a line only contains the sentinel value of -1, it outputs 
 * "No grades to average".
 * @author Dillon Roberto
 * @since 10/5/2025
 * @version v1.0
 */
public class GradeProcessing {
    /**
     * Application starts here, calling methods for pulling info
     * from input file and outputing/processing info to output file
     */
    public static void main(String[] args) throws IOException {
        String inputFile, outputFile;
        
        inputFile = getInFile();
        outputFile = getOutFile();
        
        processFile(inputFile, outputFile);
    }
    
    /**
     * Prompts the user for input file name and ensures it exists.
     * If wrong name is entered, user is reprompted to enter name.
     * @return valid input file name
     */
    public static String getInFile() {
        String fileName;
        File file;
        Scanner input = new Scanner(System.in);
        do {
            System.out.print("Enter the name of the input file: ");
            fileName = input.nextLine();
            file = new File(fileName);
            if (file.exists()) {
                return fileName;
            } else {
                System.out.println("File not found. Try again.");
            }   
        } while (true);
    }
    
    /**
     * Prompts the user for an output file name.
     * @return output file name
     */
    public static String getOutFile() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the name of the output file: ");
        return input.nextLine();
    }
    
    /**
     * Reads grades from the input file, computes statistics for
     * each line, and writes results to the output file.
     * 
     * @param inputFile input file name
     * @param outputFile output file name
     * @throws IOException if file error occurs
     */
    public static void processFile(String inputFile, 
                       String outputFile) throws IOException {
        //vars section
        int number;
        int numOfA, numOfB, numOfC, numOfD, numOfF;
        int min, max, total, count;
        double avg;
        int set = 1;

        File file = new File(inputFile);
        Scanner fileScan = new Scanner(file);
        PrintWriter outStream = new PrintWriter(outputFile);
        
        //outer while loop for each line
        while (fileScan.hasNextLine()) {
            Scanner lineScanner = new Scanner(fileScan.nextLine());

            //reset defaults for each new line
            numOfA = numOfB = numOfC = numOfD = numOfF = 0;
            total = count = 0;
            min = 100;
            max = 0;

            //inner while loop to process each grade
            while (lineScanner.hasNextInt()) {
                number = lineScanner.nextInt();
                //sentinel value found
                if (number == -1) {
                    break;
                }
                //if new value is less than default 100, updated
                if (number < min) {
                    min = number;
                }
                //if new value is greater than default 0, updated
                if (number > max) {
                    max = number;
                }   
                //counts grades for each letter
                if (number >= 90) {
                    numOfA++;
                } else if (number >= 80) {
                    numOfB++;
                } else if (number >= 70) {
                    numOfC++;
                } else if (number >= 60) {
                    numOfD++;
                } else {
                    numOfF++;
                }
                total += number;  //sum of all grades so far
                count++;          //how many grades are processed
            }

            //writes header information to output file
            outStream.println("Set " + set + 
                              " of grades calculated");
            //cases of just sentinel value present
            if (count == 0) {
                outStream.println("No grades to average");
            //writes grading information to output file
            } else {
                outStream.println("Number of As: " + numOfA);
                outStream.println("Number of Bs: " + numOfB);
                outStream.println("Number of Cs: " + numOfC);
                outStream.println("Number of Ds: " + numOfD);
                outStream.println("Number of Fs: " + numOfF);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                avg = (double) total / count;
                outStream.printf("The avg score is: %.1f%n", avg);
            }
            //divider line between grade sets 1-# in user file
            outStream.println();
            //moves to next set of data
            set++;
        }

        //close streams
        fileScan.close();
        outStream.close();

        //console messages to confirm
        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at: " + outputFile);
    }
}