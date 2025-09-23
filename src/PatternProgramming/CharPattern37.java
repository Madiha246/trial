package PatternProgramming;

public class CharPattern37 {
	public static void main(String[] args) {
		 int n=3;char ch='A';
		 	for(int i=1;i<=n;i++) {
		 		char ch1=ch;
		 		for(int j=1;j<=n;j++) {
		 			 System.out.print(ch1);
		 			 ch1+=n;
		 		}
				System.out.println();
				ch++;
		     }
	}
}
