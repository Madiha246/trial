package NumberPrograms;

import java.util.Scanner;

public class SquareRootofgivenNo {

	public static void main(String[] args) {
		Scanner scn =new Scanner(System.in);
		System.out.println("enter no");
		int n=scn.nextInt();
		boolean flag=false;
		for(int i=1;i<=n;i++) {
			if(i*i==n) {
				flag=true;
				System.out.println(i);
				break;
			}
		}
        
		if(flag==false) System.out.println("no doesnt have square root");
	}

}

