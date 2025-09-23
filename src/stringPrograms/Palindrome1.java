package stringPrograms;

import java.util.Scanner;

public class Palindrome1 {

	public static void main(String[] args) {
        
		Scanner scan =new Scanner(System.in);
		System.out.println("enter the name");
		String s=scan.next();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			rev=rev+ch;
		}
		if(rev.equals(s)) System.out.println("Is Palindrome");
		else System.out.println("not palindrome");
	}

}
