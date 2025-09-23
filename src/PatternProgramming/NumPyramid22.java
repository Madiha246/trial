package PatternProgramming;

public class NumPyramid22 {

	public static void main(String[] args) {
		 int n=3;
		 int num=1;
			for(int i=1;i<=n*2-1;i++) {
				int num1=num;
				for(int j=1;j<=n*2-1;j++) {
			       if(i+j>=n+1&&j-i<=n-1&&i-j<=n-1&&i+j<=n*3-1) {
			    	   System.out.print(num1 +" ");
			    	   if(j<n) num1--;
			    	   else num1++;
			    	   }else
			    		   System.out.print("  ");
			       }
			       System.out.println();
			       if(i<n) num++;
			       else num--;
			       }
		  }
	}
			



