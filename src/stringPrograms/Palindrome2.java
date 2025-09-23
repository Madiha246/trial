package stringPrograms;

import java.util.Scanner;

public class Palindrome2 {

	public static void main(String[] args) {
        
		Scanner scan =new Scanner(System.in);
		System.out.println("enter the name");
		String s=scan.next();
		boolean flag=false;
		int temp=0,temp1=s.length()-1;
		while(temp<temp1) {
			if(s.charAt(temp)==s.charAt(temp1)) {
				flag=true;
				temp++;
				temp1--;
			}else {
				flag=false;
				break;
			}
		}
		
		if(flag==true) System.out.println("Is Palindrome");
		else System.out.println("not palindrome");
	}

}
