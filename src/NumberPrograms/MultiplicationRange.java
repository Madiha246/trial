package NumberPrograms;

import java.util.Scanner;

public class MultiplicationRange {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter the starting  no");
		int start=scn.nextInt();
		System.out.println("Enter the end no");
		int end=scn.nextInt();
		for(int i=start;i<=end;i++) {
			System.out.println("Table "+i);
			for(int j=i;j<=10;j++) {
				System.out.println(i+"*"+j+"="+i*j);
			}
		}

	}

}
