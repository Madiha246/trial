package PatternProgramming;

public class CharPattern35 {

	public static void main(String[] args) {
		 int n=3; char ch='A';
		 for(int i=1;i<=n*2-1;i++) {
			 for(int j=1;j<=n;j++) {
					if(i+j>=n+1&&i-j<=n-1) {
			     	   System.out.print(ch);}
					else
						System.out.print(" ");
		 	}
				System.out.println();
			    ch++;
		      }
			}
	}




