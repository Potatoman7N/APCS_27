/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
   public static String translateSentence(String a){
         String First = a.substring(0,1);
         String Second = a.substring(1,2);
      for(int b = 0; b<a.length(); b++){
         if(a.indexOf(" ")){
            a = a.substring(0, a.indexOf(" "));
            First = a.substring(0,1);
            Second = a.substring(1,2);
         if(First.equalsIgnoreCase("A")||First.equalsIgnoreCase("E")||First.equalsIgnoreCase("I")||First.equalsIgnoreCase("O")||First.equalsIgnoreCase("U")){
            a = a + "-" + "way";
         }
         if(!First.equalsIgnoreCase("A")&&!First.equalsIgnoreCase("E")&&!First.equalsIgnoreCase("I")&&!First.equalsIgnoreCase("O")&&!First.equalsIgnoreCase("U")){
            if(Second.equalsIgnoreCase("A")||Second.equalsIgnoreCase("E")||Second.equalsIgnoreCase("I")||Second.equalsIgnoreCase("O")||Second.equalsIgnoreCase("U")){
               a = a.substring(Second) +"-"+ First+"ay";
            }
            else if(!Second.equalsIgnoreCase("A")&&!Second.equalsIgnoreCase("E")&&!Second.equalsIgnoreCase("I")&&!Second.equalsIgnoreCase("O")&&!Second.equalsIgnoreCase("U")){
               a = a.substring((Second)) + "-" + First + Second +"ay";
         }
         }
   }
      }
   }
	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a sentence: ");
      String text1 = sc.nextLine();
      System.out.println("Here's your sentence in Pig Latin!");
	}
}
