package MASTERY;

import java.io.*;
import java.util.Random;
import java.util.Scanner;

public class WordGuess1 
{
    public static void main(String[] args) 
    {
        final String FLAG = "!";
        
        //Create a File object with the name of your file as the parameter
        File textFile = new File("C:\\Users\\49052003\\git\\CS30F2026\\Chapter11\\src\\MASTERY\\words.txt");
        //Declare a FileReader object
        FileReader in;
        //Declare a BufferedReader object
        BufferedReader readFile;
        //Create a random number object
        Random rand = new Random();
        
        int numWords, wordToGuess;
        String secretWord = "";
        String wordSoFar = "", updatedWord = "";
        String letterGuess, wordGuess = "";
        int numGuesses = 0;

        /* select secret word */
        try 
        {
            //Initialize the FileReader object with the File object
            in = new FileReader(textFile);
            //Initialize the BufferedReader object with the FileReader as a parameter
            readFile = new BufferedReader(in);
            
            //Get the number of words in the file using readFile
            numWords = Integer.parseInt(readFile.readLine());
            
            //Update wordToGuess using the random object and number of words read plus one
            wordToGuess = rand.nextInt(numWords) + 1;
            
            //Iterate through the wordToGuess slots
            for (int i = 0; i < wordToGuess; i++) 
            {
                //Update the secret word from the lines read from the file
                secretWord = readFile.readLine();
            }
            
            //Close your BufferedReader object
            readFile.close();
            //Close your FileReader object
            in.close();
            
        } catch (FileNotFoundException e) 
        {
            System.out.println("File does not exist or could not be found.");
            System.err.println("FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Problem reading file.");
            System.err.println("IOException: " + e.getMessage());
        }

        /* begin the game */
        System.out.println("WordGuess game.\n");
        
        //Iterate through the secret word, and update wordSoFar to represent dashes
        for (int i = 0; i < secretWord.length(); i++) 
        {
            wordSoFar += "-"; // wordSoFar as dashes
        }
        //Output the word so far using dashes
        System.out.println(wordSoFar + "\n");

        /* allow player to make guesses */
        Scanner input = new Scanner(System.in);
        do 
        {
            //Prompt for a letter
            System.out.print("Enter a letter (" + FLAG + " to guess entire word): ");
            letterGuess = input.nextLine();
            letterGuess = letterGuess.toUpperCase();
            
            /* increment number of guesses */
            numGuesses += 1;

            /* player correctly guessed a letter--extract string in wordSoFar up to the letter
             * guessed and then append guessed letter to that string. Next, extract rest of
             * wordSoFar and append after the guessed letter */
            if (secretWord.indexOf(letterGuess) >= 0) 
            {
                updatedWord = wordSoFar.substring(0, secretWord.indexOf(letterGuess));
                updatedWord += letterGuess;
                updatedWord += wordSoFar.substring(secretWord.indexOf(letterGuess) + 1);
                wordSoFar = updatedWord;
            }

            /* display guessed letter instead of dash */
            System.out.println(wordSoFar + "\n");
            
        } while (!letterGuess.equals(FLAG) && !wordSoFar.equals(secretWord));

        /* finish game and display message and number of guesses */
        if (letterGuess.equals(FLAG)) 
        {
            System.out.println("What is your guess? ");
            wordGuess = input.nextLine();
            wordGuess = wordGuess.toUpperCase();
        }
        
        if (wordGuess.equals(secretWord) || wordSoFar.equals(secretWord)) 
        {
            System.out.println("You won!");
        } else {
            System.out.println("Sorry. You lose.");
        }
        
        System.out.println("The secret word is " + secretWord);
        System.out.println("You made " + numGuesses + " guesses.");
        
        input.close();
    }
}

// SCREEN DUMP

/**
WordGuess game.

-----

Enter a letter (! to guess entire word): r
----R

Enter a letter (! to guess entire word): w
W---R

Enter a letter (! to guess entire word): a
WA--R

Enter a letter (! to guess entire word): t
WAT-R

Enter a letter (! to guess entire word): !
WAT-R

What is your guess? 
water
You won!
The secret word is WATER
You made 5 guesses.
**/
