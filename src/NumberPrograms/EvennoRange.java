package NumberPrograms;

import java.util.Scanner;

public class EvennoRange {

	public static void main(String[] args) {
		Scanner scn= new Scanner(System.in);
		System.out.println("enter starting range");
		int st=scn.nextInt();
		System.out.println("enter ending range");
		int end= scn.nextInt();
		int sum=0;
		for(int i=st;i<=end;i++) {
			if(i%2==0) {
				sum+=i;
			}   
		}
		System.out.println(sum);
	}
}