package MASTERY;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class CountVowels 
{
    public static void main(String[] args) 
    {
        File textFile;
        FileReader in;
        BufferedReader readFile;
        String fileName;
        String lineInFile, lowercaseText, letter;
        
       
        int vowelTotal = 0;

        /* prompt the user for the name of the file */
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the name of the file: ");
        fileName = input.nextLine();
        input.close();

        /* count the vowels in the file */
        try 
        {
            //new File object required
            textFile = new File(fileName);
            //new File reader object required
            in = new FileReader(textFile);
            //new BufferedReader object required
            readFile = new BufferedReader(in);

            //read the lines from the file
            while ((lineInFile = readFile.readLine()) != null) 
            {
                //as lines are read convert them to lower case
                lowercaseText = lineInFile.toLowerCase();

                //iterate through the lower case text
                for (int i = 0; i < lowercaseText.length(); i++) 
                {
                    //using the String class
                    letter = lowercaseText.substring(i, i + 1);

                    //check if each character traverse throug is a vowel
                    if (letter.equals("a") || letter.equals("e") || letter.equals("i") || 
                        letter.equals("o") || letter.equals("u")) {
                        //update total vowels
                        vowelTotal++;
                    }
                }
            }

            //user wants to know the number of vowels inside a file name
            System.out.println("The number of vowels in " + fileName + " is " + vowelTotal + ".");

            //close BufferedReader object
            readFile.close();
            //close FileReader object
            in.close();

        } catch (FileNotFoundException e) 
        {
            System.out.println("File does not exist or could not be found.");
            System.err.println("FileNotFoundException: " + e.getMessage());
        } catch (IOException e) 
        {
            System.out.println("Problem reading file.");
            System.err.println("IOException: " + e.getMessage());
        }
    }
}
/*
 Enter the name of the file: C:\Users\49052003\git\CS30F2026\Chapter11\src\MASTERY\words.txt
The number of vowels in C:\Users\49052003\git\CS30F2026\Chapter11\src\MASTERY\words.txt is 18.
 */


