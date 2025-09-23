package PatternProgramming;

import java.util.Scanner;

public class Pyramid16{

	public static void main(String[] args) {
		
			Scanner scn = new Scanner(System.in);
			System.out.println("Enter the no");
			int n=scn.nextInt();
			
			for(int i=1;i<=n;i++) {
				for(int j=1;j<=2*n-1;j++) {
			if(i<=j&&i+j<=n*2)
				System.out.print("*");
			else 
				System.out.print(" ");
			}
			
          System.out.println();
	}
 }
}
