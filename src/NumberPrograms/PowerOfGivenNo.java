package NumberPrograms;

import java.util.Scanner;

public class PowerOfGivenNo {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("enter a no");
		int n=scn.nextInt();
		int p=3,res=1;
		for(int i=1;i<=p;i++) {
			res=res*n;
		}
		System.out.println(res);
	}

}
