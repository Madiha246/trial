package NumberPrograms;

import java.util.Scanner;

public class OddnoInRange {

	public static void main(String[] args) {
		Scanner scn =new Scanner(System.in);
		System.out.println("enter starting range");
		int st= scn.nextInt();
		System.out.println("enter ending range");
		int end=scn.nextInt();
		for(int i=st;i<=end;i++) {
			if(i%2==1);
			System.out.println(i);
			
		}
	}

}
