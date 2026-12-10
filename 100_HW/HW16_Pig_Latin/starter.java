/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
   public static void translateSentence(String a){
         String First = a.substring(0,1);
         String Second = a.substring(1,2);
         int n = 0;
         int lengthcounter = 1;
         String seperateWords = null;
         String lastword = null;
      for(int i = 0; a.indexOf(" ") > -1; i++){
            n = a.indexOf(" ");
            First = a.substring(0,1);
            Second = a.substring(1,2);
            seperateWords = a.substring(0,n);
         if(First.equalsIgnoreCase("A")||First.equalsIgnoreCase("E")||First.equalsIgnoreCase("I")||First.equalsIgnoreCase("O")||First.equalsIgnoreCase("U")){
            seperateWords = seperateWords + "-" + "way";
         }
         if(!First.equalsIgnoreCase("A")&&!First.equalsIgnoreCase("E")&&!First.equalsIgnoreCase("I")&&!First.equalsIgnoreCase("O")&&!First.equalsIgnoreCase("U")){
            if(Second.equalsIgnoreCase("A")||Second.equalsIgnoreCase("E")||Second.equalsIgnoreCase("I")||Second.equalsIgnoreCase("O")||Second.equalsIgnoreCase("U")){
               seperateWords = seperateWords.substring(1) +"-"+ First+"ay";
            }
            else if(!Second.equalsIgnoreCase("A")&&!Second.equalsIgnoreCase("E")&&!Second.equalsIgnoreCase("I")&&!Second.equalsIgnoreCase("O")&&!Second.equalsIgnoreCase("U")){
               seperateWords = seperateWords.substring((2)) + "-" + First + Second +"ay";
         }
         }
         a = a.substring(n+1);
         lengthcounter++;
         System.out.print(seperateWords + " ");
      }
         lastword = a;
         n = a.indexOf(" ");
            First = a.substring(0,1);
            Second = a.substring(1,2);
         if(First.equalsIgnoreCase("A")||First.equalsIgnoreCase("E")||First.equalsIgnoreCase("I")||First.equalsIgnoreCase("O")||First.equalsIgnoreCase("U")){
            lastword = lastword + "-" + "way";
         }
         if(!First.equalsIgnoreCase("A")&&!First.equalsIgnoreCase("E")&&!First.equalsIgnoreCase("I")&&!First.equalsIgnoreCase("O")&&!First.equalsIgnoreCase("U")){
            if(Second.equalsIgnoreCase("A")||Second.equalsIgnoreCase("E")||Second.equalsIgnoreCase("I")||Second.equalsIgnoreCase("O")||Second.equalsIgnoreCase("U")){
               lastword = lastword.substring(1) +"-"+ First+"ay";
            }
            else if(!Second.equalsIgnoreCase("A")&&!Second.equalsIgnoreCase("E")&&!Second.equalsIgnoreCase("I")&&!Second.equalsIgnoreCase("O")&&!Second.equalsIgnoreCase("U")){
               lastword = lastword.substring((2)) + "-" + First + Second +"ay";
         }
         }
      System.out.print(lastword);
   }
	public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a sentence: ");
      String text1 = sc.nextLine();
      System.out.println("Here's your sentence in Pig Latin!");
      translateSentence(text1);
	}
}
