/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a word");
		String inputword = sc.nextLine();
		String [] arr = new String[1000];
		System.out.println("Letter by letter: ");
		for(int i = 0; i<inputword.length(); i++){
			arr[i] = inputword.substring(i,i+1);
			System.out.println(i + " " + arr[i]);
		}

		
	}
}
