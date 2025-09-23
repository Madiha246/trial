package PatternProgramming;

public class NumPyramid17 {

	public static void main(String[] args) {
		 int n=3;
			for(int i=1;i<=n*2;i++) {
				for(int j=1;j<=n;j++) {
			   if(i+j<=n*2&&i>=j)
					System.out.print(i);
			   else
				   System.out.print(" ");
		   }
		System.out.println();
		}

	}

	
	}


