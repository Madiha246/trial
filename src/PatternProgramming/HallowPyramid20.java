package PatternProgramming;

import java.util.Scanner;

public class HallowPyramid20{

	public static void main(String[] args) {
		
			Scanner scn = new Scanner(System.in);
			System.out.println("Enter the no");
			int n=scn.nextInt();
			
			for(int i=1;i<=n;i++) {
				for(int j=1;j<=n*2-1;j++) {
			if(i==1||i==j||i+j==n*2)
				System.out.print("*");
			else 
				System.out.print(" ");
			}
			
          System.out.println();
	}
}
}
