package PatternProgramming;

import java.util.Scanner;

public class DiamondHallow24{

	public static void main(String[] args) {
		
			Scanner scn = new Scanner(System.in);
			System.out.println("Enter the no");
			int n=scn.nextInt();
			
			for(int i=1;i<=n*2-1;i++) {
				for(int j=1;j<=n*2-1;j++) {
			if(i+j==n+1||j-i==n-1||i-j==n-1||i+j==n*3-1)
				System.out.print("* ");
			else 
				System.out.print("  ");
			}
			
          System.out.println();
	}
}
}
