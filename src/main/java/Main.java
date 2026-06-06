/*
  File name: Main.java
  Program name: Number Guess/Encrypt a message
  Description: Number guesser and message encrypter with a menu.
  Developers: Abraham Ntsi & Alejandro Joya
  Class: CIS 131 Data Structures using Java.
  Date: May 8, 2025
  Program version: 3.0
*/

import java.util.Random;
import java.util.Scanner;

public class Main {
    
    // Random number generator for numbers 1-100.
    public static int generateRandom() {
      Random randGen = new Random();
      int random = randGen.nextInt(100) + 1;
      return random;
    }

    // Method to get user's integers. Handles exceptions if user input is invalid.
    public static int getInt(Scanner scnr) {
      // Boolean solely to keep the 'while' loop running until it returns a valid integer.
      boolean valid = false;
      // String that will take user input from a Scanner.
      String userInput;
      // When the user inputs a valid integer, it will be stored in this variable.
      int userInt;

      // Loop to get valid user input.
      // 'valid' will always be false. The only way to exit this loop is to reach the return statement.
      while (valid == false) {
        // Get user's input from the Scanner.
        userInput = scnr.nextLine();
        // Try turning the user's input into an integer...
        try {
          userInt = Integer.parseInt(userInput);
          // If it is an integer, is it a valid number between 1 and 100?
          // If not, show an error and then the loop restarts.
          if (userInt <= 0 || userInt >= 101) {
            System.out.println("Invalid input. Please input a valid number between 1 and 100.");
          }
          // If it is a valid number between 1 and 100, return that number to exit the loop. 
          else {
            return userInt;
          }
        // If user's input isn't an integer, catch the NumberFormatException and display this message instead.
        }
        catch (NumberFormatException e) {
          System.out.println("Invalid input. Please input a valid number between 1 and 100.");
        }
      }
      // Return statement for a non-void method.
      return -1;
    }
    
    // Same as getInt, except with no "number 1-100" requirement, specifically for the encryptDecrypt method.
    public static int encryGetInt(Scanner scnr) {
      boolean valid = false;
      String userInput;
      int userInt;
      
      while (valid == false) {
        userInput = scnr.nextLine();
        try {
          userInt = Integer.parseInt(userInput);
          return userInt;  
        } 
        catch (NumberFormatException e) {
          // This time the program just asks for any number instead of a number between 1-100.
          System.out.println("Invalid input. Please input a number.");
        }
      }
      return -1;
    }

    // Method for Player vs CPU guessing game.
    public static void userGuess() {
      // Scanner for user's guesses.
      Scanner scnr = new Scanner(System.in);
      // Count the number of guesses it takes the user to get the number.
      int guessCounter = 0;
      // Call the generateRandom() method to get a random number between 1 and 100.
      int numToGuess = generateRandom();
      // Uses the getInt() method to store the user's guess.
      int userGuess = 0;

      System.out.println("Guess a number between 1 and 100!");
      // While the user hasn't guessed the right number..
      while (userGuess != numToGuess) {
        // Use the getInt() method to take user input.
        userGuess = getInt(scnr);
        // If the user's guess is lower than the random number, tell the user that the number is higher...
        if (userGuess < numToGuess) {
          System.out.println("Incorrect! The number is higher.");
          // then increment the guess counter.
          ++guessCounter;
        }
        // If the user's guess is higher than the random number, tell the user that the number is lower.
        else if (userGuess > numToGuess) {
          System.out.println("Incorrect! The number is lower.");
          ++guessCounter;
        }
        // If the user gets the number first try (guessCounter is never incremented), display this message.
        else if (userGuess == numToGuess && guessCounter == 0) {
          System.out.println("Wow, you got the number first try!");
        }
        // Otherwise, tell the user how many tries it took them to get the number.
        else if (userGuess == numToGuess) {
          System.out.println("Correct! You got the number in " + (guessCounter + 1) + " tries!");
        }
      }
    }

    // Method for CPU vs Player guessing game. Uses the binary search approach.
    public static void binaryGuess() {
      // Scanner for user input.
      Scanner scnr = new Scanner(System.in);
      // Counts the amount of guesses it takes the computer to get the number.
      int guessCounter = 0;
      // High and low variables for the binary search. Low is initialzed with 1 and high is initialzed with 100.
      int low = 1;
      int high = 100;
      int userInt = 0;
      
      
      System.out.println("Input a number between 1 and 100. I won't peek!");
      // Use the getInt() method to take user input.
      userInt = getInt(scnr);
      System.out.println("\nAlright..");

      // String for user's "higher" or "lower" response. Will take Scanner input.
      String highOrLow = "";
      // String for user's "yes" or "no" response. Will take Scanner input.
      String yesOrNo = "";
      // Boolean to keep the while loop going until the computer is done guessing.
      boolean yayOrNay = false;
      // While the computer hasn't gotten the number yet...
      while (yayOrNay == false) {
        // Mid variable for binary search, intialzed with 50.
        int mid = (high + low) / 2;
        // Computer starts by guessing the midpoint, 50.
        if (guessCounter == 0) {
          System.out.println("I'll start with good ol' reliable " + mid + "!\nDid I get it?");
        }
        // After the first guess, display a different message.
        else {
          System.out.println("I'm thinking it's ..." + mid + "!\nDid I get it?");
        }
        // Ask the user if the computer has guessed the number yet.
        yesOrNo = scnr.next();
        // If the user says yes...
        if (yesOrNo.equals("y") || yesOrNo.equals("Y") || yesOrNo.equals("yes") || yesOrNo.equals("Yes")) {
          // Print "Yay!" ...
          System.out.println("Yay!");
          // then verify that the computer did guess correctly.
          // If the computer did guess correctly..
          if (userInt == mid) {
            // print a different message if the computer got it on it's last attempt.
            if (guessCounter + 1 == 7) {
              System.out.println("Phew! I got it in " + (guessCounter + 1) + " tries!");
              yayOrNay = true;
            }
            // print a different message if the computer get's it first try.
            else if (guessCounter == 0) {
              System.out.println("First try!!! You can never go wrong with ol' reliable...");
              yayOrNay = true;
            }
            // print the normal message for how many tries it took.
            else {
              System.out.println("I got it in " + (guessCounter + 1) + " tries!");
              yayOrNay = true;
            }
          }
          // If the computer didn't guess correctly yet the user claims that it did, print this message and continue the while loop
          else {
            System.out.println("Wait... you lied to me :(\nLet's try this again..\n");
          }
        }
        // If the user says no...
        else if (yesOrNo.equals("n") || yesOrNo.equals("N") || yesOrNo.equals("no") || yesOrNo.equals("No")) {
          // If the guessCounter hits 6 with no valid answers (7 tries), display this message and exit the game. Should only display if the user inputs incorrect hints.
          if (guessCounter == 6) {
            System.out.println("\nAh, I didn't get it.. Please make sure you gave me the correct hints and try again.");
            break;
          }
          // Ask the user if the number is higher or lower.
          System.out.println("Can I get a hint? Is the number higher or lower?");
          // Display this helper message only on the first attempt.
          if (guessCounter == 0) {
            System.out.println("(type 'higher' or 'lower.' 'H' and 'L' also works.)\n");
          }
          // Get "higher" or "lower" from user's input using the Scanner.
          highOrLow = scnr.next();
          if (highOrLow.equals("higher") || highOrLow.equals("Higher") || highOrLow.equals("high") || highOrLow.equals("High") || highOrLow.equals("h") || highOrLow.equals("H")) {
            // If the user says the number is higher, the low number is now mid + 1. 
            // After that, increment the guess counter.
            System.out.println("Okay..");
            low = mid + 1;
            ++guessCounter;
          }
          else if (highOrLow.equals("lower") || highOrLow.equals("Lower") || highOrLow.equals("low") || highOrLow.equals("Low") || highOrLow.equals("l") || highOrLow.equals("L")) {
            // If the user says the number is lower, the high number is now mid - 1.
            System.out.println("Okay..");
            high = mid - 1;
            ++guessCounter;
          }
            
          /* Lines 177-184 effectively operate the binary search.
             Basically, if the number is higher than 50, eliminate numbers 1-50 from contention.
             On the flip side, if it's lower than 50, eliminate numbers 51-100 from contention.
             Remember the "mid = (high + low) / 2" line from earlier?
             In a binary search, you halve the amount of possible elements until you reach the desired number
             So if the number is higher than 50, there are 50 posssible numbers.
             If it's higher (or lower) than 75, there are 25 possible numbers.. and so forth
             A binary search is efficient enough to get the number in 7 tries or less.
          */

          // If the user doesn't input "higher" or "lower," display an error and send them back to "yes" or "no"
          else {
            System.out.println("Invalid input.\n");
          }
        }
        // If the user doesn't input "yes" or "no," display an error and ask for valid input.
        else {
          System.out.println("Invalid input. Please type 'yes' or 'no.' 'Y' and 'N' also works.\n");
        }
      }
    }

    //Encrypt method to take the user message input and shift input.
    public static String encrypt(String message, int shift){
        //Allows me to manipulate the string easier.
        StringBuilder encryptedMessage = new StringBuilder();
        //In case of any capital letters it'll convert it to lowercase in order to simplify encrypting.
        message = message.toLowerCase();
        //For loop to run through the length of the message inputted.
        for (int i = 0; i < message.length(); i++){
          //Sets the character to c at each index. 
          char c = message.charAt(i);
          //If statement that only affects characters and avoids special characters and spaces.
          if (Character.isLetter(c)){
            //Algorithm that uses the ASCII code for 'a' to dictate what the character should be after the shift.
            c = (char)((c - 'a' + shift + 26) % 26 + 'a');
          }
          //Condition to avoid the spaces and special characters in the message.
          encryptedMessage.append(c);
        }
        //Return the original message encrypted with whatever the shift value that was made.
        return encryptedMessage.toString();
      }
      //Decrypt method to show the initial message being decoded
      public static String decrypt(String message, int shift){
        //Allows me to manipulate the string easier.
        StringBuilder decryptedMessage = new StringBuilder();
        //For loop to run through the length of the message.
        for (int i = 0; i < message.length(); i++){
          //Sets the character to c at each index. 
          char c = message.charAt(i);
          //If statement that only affects characters and avoids special characters and spaces.
          if (Character.isLetter(c)){
            //Algorithm that uses the ASCII code for 'a' to dictate what the character should be after the shift.
            c = (char)((c - 'a' - shift + 26) % 26 + 'a');
          }
          //Condition to avoid the spaces and special characters in the encrypted message.
          decryptedMessage.append(c);
        }
        //Returns the encrypted message back as the original message.
        return decryptedMessage.toString();
      }
      //Method that runs both the encrypt and decrypt methods.
      public static void encryptDecrypt() {
        //Takes user input for the message they want to encrypt.
        Scanner in = new Scanner(System.in);
        //Print statement that asks for a user input.
        System.out.println("Enter a message to encrypt: ");
        //Sets string message with the user's input.
        String message = in.nextLine();
        //Asks for the shift value that the user wants shift the value of each character.
        System.out.println("Enter the shift value for the message: ");
        //Sets integer shift with the user's input.
        int shift = encryGetInt(in);
        //Intializes a string calling on the encrypt method with the values inputted.
        String encryptedMessage = encrypt(message, shift);
        //Print statement that prints the ecrypted message.
        System.out.println("Encrypted message is: " + encryptedMessage);
        //Intializes a string calling on the decrypt method with the values inputted.
        String decryptedMessage = decrypt(encryptedMessage, shift);
        //Print statement that prints the decrpyted message.
        System.out.println("Decrypted message is: " + decryptedMessage);
      }
  

    // Method for the menu. Displays the different options of the program.
    public static void displayMenu() {
      System.out.println(" __________________________________________");
      System.out.println("| ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~|");
      System.out.println("|                                          |");
      System.out.println("|             Choose an Option             |");
      System.out.println("|                                          |");
      System.out.println("|   1.  Number Guess (Player vs CPU)       |");
      System.out.println("|   2.  Number Guess (CPU vs Player)       |");
      System.out.println("|   3.       Encrypt a message             |");
      System.out.println("|                                          |");
      System.out.println("|   0.             Quit                    |");
      System.out.println("| ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~ * ~|");
      System.out.println(" ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
    }

    

    // Main; Handles menu functions.
    public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      // String that will take user's input with a Scanner.
      String option = "";
      // Boolean to keep the menu showing unless the user quit's the program.
      boolean showMenu = true;
      boolean replay = true;
      // While the menu is up...
      while (showMenu == true) {
        // Call the displayMenu method/
        displayMenu();
        option = scnr.next();
        // If the user picks option 1, play the Player vs CPU game.
        if (option.equals("1")) {
            userGuess();
            // While loop to replay program without showing menu with yes or no options.
            while (replay == true) {
                System.out.println("\nPlay again? (y/n)");
                option = scnr.next();
                if (option.equals("y") || option.equals("Y") || option.equals("yes") || option.equals("Yes")) {
                    userGuess();
                }
                else if (option.equals("n") || option.equals("N") || option.equals("no") || option.equals("No")) {
                    System.out.println("Thanks for playing!");
                    // Go back to menu.
                    break;
                }
                else {
                    System.out.println("Error. Please select a valid option (y/n)");
                }
            }
        }
        // If the user picks option 2, play the CPU vs Player game.
        else if (option.equals("2")) {
            System.out.println("\nWould you like me to guess your number? I'll get it in 7 or less tries!");
            binaryGuess();
            while (replay == true) {
                System.out.println("\nPlay again? (y/n)");
                option = scnr.next();
                if (option.equals("y") || option.equals("Y") || option.equals("yes") || option.equals("Yes")) {
                    binaryGuess();
                }
                else if (option.equals("n") || option.equals("N") || option.equals("no") || option.equals("No")) {
                    System.out.println("Thanks for playing!");
                    break;
                }
                else {
                    System.out.println("Error. Please select a valid option (y/n)");
                }
            }
        }
        // If the user picks option 3, run the encryptDecrypt method.
        else if (option.equals("3")) {
          encryptDecrypt();
            while (replay == true) {
                System.out.println("\nWould you like to encrypt another message? (y/n)");
                option = scnr.next();
                if (option.equals("y") || option.equals("Y") || option.equals("yes") || option.equals("Yes")) {
                    encryptDecrypt();
                }
                else if (option.equals("n") || option.equals("N") || option.equals("no") || option.equals("No")) {
                    System.out.println("Have fun with your encrypted message!");
                    break;
                }
                else {
                    System.out.println("Error. Please select a valid option (y/n)");
                }
            }
        }
        // If the user picks option 0, quit the program.
        else if (option.equals("0")) {
          break;
        }
        // If the user types an invalid option, show an error and ask for valid input. 
        else {
          System.out.println("Error. Please select a valid option.");
        }
      }
  }
}