/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Wizard [] a = new Wizard[100];
		Warrior [] b = new Warrior[100];
		int checknumwiz = 100;
		int checknumwar = 100;
		int i = 0;
		int i2 = 0;
		for(int c = 0; c<100; c++){
			a[c] = new Wizard();
			b[c] = new Warrior();
		}
		while((checknumwiz > 0)&&(checknumwar > 0)){
			if(checknumwiz == 0){
				break;
			}
			if(checknumwar == 0){
				break;
			}
			a[i].attack(b[i2]);
			if(b[i2].isDead()){
				checknumwar--;
				i2++;
			}
			if(i2 >= 100){
				break;
			}
			b[i2].attack(a[i]);
			if(a[i].isDead()){
				checknumwiz--;
				i++;
			}
			if(i >= 100){
				break;
			}
		}
		if(checknumwar == 0){
				System.out.println("Wizards won with " + checknumwiz + " left in their army");
			}
		if(checknumwiz == 0){
				System.out.println("Warriors won with " + checknumwar + " left in their army");
			}
	}
}
