package stacksandqueues;

import java.util.*;
/**
*Demonstates using a stack to check for palindrome strings.
*
* @author Lisa Miller modified from Scott Robertson's example
* @since 10/3/2016
*/
public class Palindrometer {
   
   /** ArrayDeque used as a Stack. */ 
   private Deque<Character> charStack = new ArrayDeque<Character>();

   /** checks to see if a String is a Palindrome.
   * @param s String to check.
   * @return true or false that s is a palindrome.
   */
   public boolean isPalindrome(String s) {
      boolean result = false;
      buildStack(s);
      if (s.equalsIgnoreCase(getReverse())) {
         result = true;
      }
      return result;
   }
   
   /**
   * Puts chars in string into stack.
   * @param s String to split into chars.
   */
   private void buildStack(String s) {
      for (int i = 0; i < s.length(); i++) {
         charStack.push(s.charAt(i));
      }
   }
   
   /**
   * pops stack and makes reversed String.
   * @return the String in reverse char order
   */
   private String getReverse() {
      StringBuilder result = new StringBuilder();
      while (charStack.size() != 0) {
         result.append(charStack.pop());
      }
      System.out.println("getReverse: " + result.toString());
      return result.toString();
   }
		/**
		* Driver code to test class.
		*
		* @param args not used.
		*/
   public static void main(String[] args) {
   
      Palindrometer myPal = new Palindrometer();
      String s = new String("Otto");
      String s2 = "ASantadoglivedasadevilGodatNASA";
      String s3 = "AmanaplanacatahamayakayamahatacanalPanama";
      String s4 = "ICS211";
   
      System.out.println("Is the string: \"" + s + "\" a palindrome?");
      System.out.println(myPal.isPalindrome(s));
      System.out.println("Is the string \"" + s2 + "\" a palindrome?");
      System.out.println(myPal.isPalindrome(s2));
      System.out.println("Is the string \"" + s3 + "\" a palindrome?");
      System.out.println(myPal.isPalindrome(s3));
      System.out.println("Is the string \"" + s4 + "\" a palindrome?");
      System.out.println(myPal.isPalindrome(s4));
   }

}