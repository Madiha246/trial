package NumberPrograms;

public class NeonNo {

	public static void main(String[] args) {
		int n=9, sum=0;
		int sq=n*n;
		while(sq>0) {
			int d=sq%10;
			sum+=d;
			sq/=10;
		}
if(sum==n) System.out.println("neon no");
else System.out.println("not neon no");
	}

}
