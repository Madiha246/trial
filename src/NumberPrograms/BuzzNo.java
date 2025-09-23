package NumberPrograms;

import java.util.Scanner;

public class BuzzNo {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the no");
		int n=scn.nextInt();
		if(n%7==0||n%10==7) {
			System.out.println("Buzz NO");
		}else {
			System.out.println("not a buzz no");
		}
	}

}
