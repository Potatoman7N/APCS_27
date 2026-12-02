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
		System.out.println("Enter a first name and last name with a space in the middle.");
		String inputword = sc.nextLine();
		String [] arr = new String[1000];
		int length = inputword.indexOf(" ");
		System.out.print("The last name is: ");
		System.out.println(inputword.substring(length+1));

		
	}
}
