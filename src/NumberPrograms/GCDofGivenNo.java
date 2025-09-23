package NumberPrograms;

import java.util.Scanner;

public class GCDofGivenNo {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the 1st no");
		int n=scn.nextInt();
		System.out.println("Enter the 2nd no");
		int n1=scn.nextInt();
		int gcd=0;
		for(int i=1;i<=n&&i<=n1;i++) {
			if(n%i==0&&n1%i==0)
				gcd=i;
		}
       System.out.println(gcd); 
	}

}
