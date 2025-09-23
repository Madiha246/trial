package PatternProgramming;

import java.util.Scanner;

public class HallowPyramid19{

	public static void main(String[] args) {
		
			Scanner scn = new Scanner(System.in);
			System.out.println("Enter the no");
			int n=scn.nextInt();
			
			for(int i=1;i<=n;i++) {
				for(int j=1;j<=n*2-1;j++) {
			if(i+j==n+1||i==n||j-i==n-1)
				System.out.print("* ");
			else 
				System.out.print("  ");
			}
			
          System.out.println();
	}
}
}
