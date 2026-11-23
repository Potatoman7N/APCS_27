/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void toStringArray(int [] arr){
			for(int i = 0; i<arr.length; i++){
				System.out.println(arr[i]);
			}
		}
		public static int getArrayAverage(int [] arr){
			int total = 0;
			for(int i = 0; i<arr.length; i++){
				total += arr[i];
			}
			return total/arr.length;

		}
		public static int getArrayMax(int [] arr){
			int max = Integer.MIN_VALUE;
			for(int i = 0; i<arr.length; i++){
			if(arr[i] > max){
				max = arr[i];
			}
			}
			return max;
		}
		public static int getArrayMin(int [] arr){
		int min = Integer.MAX_VALUE;
		for(int i = 0; i<arr.length; i++){
			if(arr[i] < min){
				min = arr[i];
			}
			}
			return min;
		}
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int[]arr = new int[100];
		int random = (int)(Math.random()*100+1);
		for(int b = 0; b <arr.length; b++){
			random = (int)(Math.random()*100+1);
			arr[b] = random;
		}
			toStringArray(arr);
			System.out.println("The average of 100 random numbers is " + getArrayAverage(arr));
			System.out.println("The Max of 100 random numbers is " + getArrayMax(arr));
			System.out.println("The Min of 100 random numbers is " + getArrayMin(arr));



		
	}
}
