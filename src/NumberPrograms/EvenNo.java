package NumberPrograms;

import java.util.Scanner;

public class EvenNo {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the no");
		int n=scn.nextInt();
		//int n=4;`
		if(n%2==0)
			System.out.println("even no");
		else
			System.out.println("not even no");

	}

}
