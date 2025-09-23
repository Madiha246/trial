package NumberPrograms;

import java.util.Scanner;

public class Highestormaxdidgitingivenno {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the no");
		int n=scn.nextInt();
        int max=n%10;
        
        while(n>0) {
        	int d=n%10;
        	if(d>max) {
        		max=d;
        	}
        	n=n/10;
        }
        System.out.println(max);
	}
	

}
