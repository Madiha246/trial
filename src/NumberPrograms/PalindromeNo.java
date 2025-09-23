package NumberPrograms;

import java.util.Scanner;

public class PalindromeNo {

	public static void main(String[] args) {
		Scanner scn =new Scanner(System.in);
		System.out.println("enter no");
		int n=scn.nextInt();
		
      int rev=0,temp=n;
      while(n>0) {
    	  int d=n%10;
    	  rev=rev*10+d;
    	  n=n/10;
    	  
      }
      if(rev==temp)
    	  System.out.println("Palindrome");
      else
    	  System.out.println("Not Palindrome");
	}

}
