package NumberPrograms;

import java.util.Scanner;

public class MinorSmallestNoInaGivenNum {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the no");
		int n=scn.nextInt();
		int min=n%10;
		while(n>0) {
			int d=n%10;
			if(d<min) {
				min=d;
			}
			n=n/10;
		}
        System.out.println(min);
	}

}
