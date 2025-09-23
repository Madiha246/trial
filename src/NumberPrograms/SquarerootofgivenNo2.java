package NumberPrograms;

import java.util.Scanner;

public class SquarerootofgivenNo2 {

	public static void main(String[] args) {
		Scanner scn =new Scanner(System.in);
		System.out.println("enter no");
		int n=scn.nextInt();
		int temp=0;
		for(int i=1;i<=n;i++) {
			if(i*i==n) {
				temp++;
				System.out.println(i);
				break;
			}
		}
		if(temp==0)  System.out.println("no doesnt have square root");

	}

}
