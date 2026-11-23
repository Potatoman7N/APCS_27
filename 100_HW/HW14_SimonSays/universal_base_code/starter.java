/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        String [] textColor = new String[1000];
        String [] actualColor = new String[1000];
        String [] backgroundColor = new String[1000];
        String [] actualbackground = new String[1000];
        String [] setwords = new String[1000];
        int wordcheck = 1;
        int b = 0;
        int e = 0;
        int f = 0;
        int g = 0;
        String typed = null;
        boolean correct = true;

        /* 
            Basics of the game:
            - Given a set of words, the player must memorize the colors
            - After a 5 second delay, the player must type in each color one at a time on separate lines
            - At any point, if they type in an incorrect color, the game ends. The game will print out the correct colors.
            - If they get them all right, the game will continue and add one more word to the series.
            - The series changes every round.
        */

        //  Given the Colors class, use the following method calls to help this program.
        // Colors.print("Test 1");         // This prints out the value given without a new line   
        // Colors.println("Test 2");       // This prints out the value given then a new line
        // Colors.print("Test 3", "BRIGHT_Red");       // 2 String parameters: Value, Color of text
        // Colors.println("Test 4", "BRIGHT_Red");     // 2 String parameters: Value, Color of text WITH a new line after
        // Colors.print("Test 5", "BRIGHT_Red", "BG_Blue");         // 3 String parameters: Value, Color of text, Color of background
        // Colors.println("Test 6", "BRIGHT_Red", "BG_Blue");       // 3 String parameters: Value, Color of text, Color of background WITH a new line after
        // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment

        if(diff == 1){
            System.out.println("--------------------------------------");
            while(true){
                for(b = 0; b<wordcheck; b++){
                    setwords[b] = getColorWord();
                    System.out.println(setwords[b]);
                }
                System.out.println("--------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println("Type the words in the correct order!");
                correct = true;
                for(e = 0; e<wordcheck; e++){
                    typed = sc.nextLine();
                    if(!typed.equalsIgnoreCase(setwords[e])){
                        correct = false;
                    }
                }
                if(correct == true){
                    wordcheck++;
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("You got it! Onto the next level!");
                }
                else if(correct == false){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS: ");
                        for(f = 0; f<wordcheck; f++){
                            System.out.print(setwords[f]);
                            System.out.print(" ");
                        }
                    break;
                }
            }


            /*
                Difficulty level 1:
                    The user will receive a series of colors as words (ex. "Red", "Blue", "Green", etc.)
                    The user must type in the colors in the correct order

                1. The game should repeat until the player loses
                2. Each round, a new set of words is generated. The game starts at 1 word and adds one more word each round.
                    - All words should be randomly chosen and stored to be checked later
                    - Print each word when generated for the user to start to memorize
                3. Tell the user to memorize the phrase then start the count down of 5 seconds
                4. After the delay, print a bunch of new lines to clear the screen
                5. Prompt the user to type in each color one at a time
                    - Take in as many inputs as there words generated
                    - Check all words against the generated list of words
                    - ALL words should be taken in, THEN you can tell the user if they lost
                    - This means checking and keeping track of if they lost or not
                6. Once all inputs are taken in 
                    - Tell the user if they lost or won
                    - If they lost, print out the correct series of colors and end the game
                    - If they won, start a new round with one more word (start back at step 1)
            */


        }
        else if(diff == 2){
            int random = (int)(Math.random()*2+1);
            System.out.println("--------------------------------------");
            while(true){
                for(b = 0; b<wordcheck; b++){
                    actualColor[b] = RandomColor();
                    textColor[b] = Colors.getColor(actualColor[b]);
                    setwords[b] = getColorWord();
                    System.out.println(textColor[b] + setwords[b]+"\u001B[0m");
                }
                System.out.println("--------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                if(random == 1){
                System.out.println("Type the TEXT in the correct order!");
                correct = true;
                for(e = 0; e<wordcheck; e++){
                    typed = sc.nextLine();
                    if(!typed.equalsIgnoreCase(setwords[e])){
                        correct = false;
                    }
                }
                if(correct == true){
                    wordcheck++;
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("You got it! Onto the next level!");
                }
                else if(correct == false){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS: ");
                        for(f = 0; f<wordcheck; f++){
                            System.out.print(setwords[f]);
                            System.out.print(" ");
                        }
                    break;
                }
                }
                else if(random == 2){
                    correct = true;
                    System.out.println("Type the text COLORS in the correct order!");
                    for(e = 0; e<wordcheck; e++){
                    typed = sc.nextLine();
                    if(!typed.equalsIgnoreCase(actualColor[e])){
                        correct = false;
                    }
                }
                if(correct == true){
                    wordcheck++;
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("You got it! Onto the next level!");
                }
                else if(correct == false){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS: ");
                    for(f = 0; f<wordcheck; f++){
                            System.out.print(setwords[f]);
                            System.out.print(" ");
                        }
                    System.out.println();
                    System.out.print("COLORS: ");
                    for(f = 0; f<wordcheck; f++){
                        if(actualColor[f].equalsIgnoreCase("Purple")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Red")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,3)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Green")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,5)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Yellow")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Blue")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,4)).toLowerCase());
                        }
                        System.out.print(actualColor[f] + " ");
                    }
                    break;
                }
                }
            }
            /*
                Difficulty level 2:
                    This should act the same as difficulty level 1 with the following changes:
                    The user will receive a series of colors as words AND as text color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text or as a color
                    The user must type in the colors in the correct order by either text or text color
                    Both the text words and the text colors should be stored to be checked later
            */


        }
        else if(diff == 3){
            int random = (int)(Math.random()*3+1);
            System.out.println("--------------------------------------");
            while(true){
                for(b = 0; b<wordcheck; b++){
                    actualbackground[b] = RandomColor();
                    actualColor[b] = RandomColor();
                    backgroundColor[b] = Colors.getBackground(actualbackground[b]);
                    textColor[b] = Colors.getColor(actualColor[b]);
                    setwords[b] = getColorWord();
                    System.out.println(backgroundColor[b] + textColor[b] + setwords[b]+"\u001B[0m");
                }
                System.out.println("--------------------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println();
                if(random == 1){
                correct = true;
                System.out.println("Type the TEXT in the correct order!");
                for(e = 0; e<wordcheck; e++){
                    typed = sc.nextLine();
                    if(!typed.equalsIgnoreCase(setwords[e])){
                        correct = false;
                    }
                }
                if(correct == true){
                    wordcheck++;
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("You got it! Onto the next level!");
                }
                else if(correct == false){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS: ");
                        for(f = 0; f<wordcheck; f++){
                            System.out.print(setwords[f]);
                            System.out.print(" ");
                        }
                    break;
                }
                }
                else if(random == 2){
                    correct = true;
                    System.out.println("Type the text COLORS in the correct order!");
                    for(e = 0; e<wordcheck; e++){
                    typed = sc.nextLine();
                    if(!typed.equalsIgnoreCase(actualColor[e])){
                        correct = false;
                    }
                }
                if(correct == true){
                    wordcheck++;
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("You got it! Onto the next level!");
                }
                else if(correct == false){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS: ");
                    for(f = 0; f<wordcheck; f++){
                            System.out.print(setwords[f]);
                            System.out.print(" ");
                        }
                    System.out.println();
                    System.out.print("COLORS: ");
                    for(f = 0; f<wordcheck; f++){
                        if(actualColor[f].equalsIgnoreCase("Purple")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Red")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,3)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Green")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,5)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Yellow")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Blue")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,4)).toLowerCase());
                        }
                        System.out.print(actualColor[f] + " ");
                    }
                    break;
                }
                }
                else if(random == 3){
                    correct = true;
                    System.out.println("Type the background color!");
                    for(e = 0; e<wordcheck; e++){
                    typed = sc.nextLine();
                    if(!typed.equalsIgnoreCase(actualbackground[e])){
                        correct = false;
                    }
                }
                if(correct == true){
                    wordcheck++;
                    System.out.println();
                    System.out.println("--------------------------------------");
                    System.out.println("You got it! Onto the next level!");
                }
                else if(correct == false){
                    System.out.println("You got it wrong! Try again!");
                    System.out.print("WORDS: ");
                    for(f = 0; f<wordcheck; f++){
                            System.out.print(setwords[f]);
                            System.out.print(" ");
                        }
                    System.out.println();
                    System.out.print("COLORS: ");
                    for(f = 0; f<wordcheck; f++){
                        if(actualColor[f].equalsIgnoreCase("Purple")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Red")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,3)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Green")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,5)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Yellow")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualColor[f].equalsIgnoreCase("Blue")){
                            actualColor[f] = actualColor[f].substring(0,1) + ((actualColor[f].substring(1,4)).toLowerCase());
                        }
                        System.out.print(actualColor[f] + " ");
                    }
                    System.out.println();
                    System.out.print("Background Colors: ");
                    for(f = 0; f<wordcheck; f++){
                        System.out.print("\u001B[0m");
                        if(actualbackground[f].equalsIgnoreCase("Purple")){
                            actualbackground[f] = actualbackground[f].substring(0,1) + ((actualbackground[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualbackground[f].equalsIgnoreCase("Red")){
                            actualbackground[f] = actualbackground[f].substring(0,1) + ((actualbackground[f].substring(1,3)).toLowerCase());
                        }
                        else if(actualbackground[f].equalsIgnoreCase("Green")){
                            actualbackground[f] = actualbackground[f].substring(0,1) + ((actualbackground[f].substring(1,5)).toLowerCase());
                        }
                        else if(actualbackground[f].equalsIgnoreCase("Yellow")){
                            actualbackground[f] = actualbackground[f].substring(0,1) + ((actualbackground[f].substring(1,6)).toLowerCase());
                        }
                        else if(actualbackground[f].equalsIgnoreCase("Blue")){
                            actualbackground[f] = actualbackground[f].substring(0,1) + ((actualbackground[f].substring(1,4)).toLowerCase());
                        }
                        System.out.print(actualbackground[f] + " ");
                    }
                    break;
                }
                }
            }
            /*
                Difficulty level 3:
                    This should act the same as difficulty level 2 with the following changes:
                    The user will receive a series of colors as words, as text color, and as background color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text, as a color, or as background color
                    The user must type in the colors in the correct order
                    All of the text words, the text colors and the background colors should be stored to be checked later
            */
        

        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }
    public static String RandomColor(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "PURPLE";
            case 1: return "RED";
            case 2: return "GREEN";
            case 3: return "YELLOW";
            case 4: return "BLUE";
            default: return "WHITE";
        }
    }


    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
