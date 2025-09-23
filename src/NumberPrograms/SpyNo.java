package NumberPrograms;

public class SpyNo {

	public static void main(String[] args) {
		int n=123, sum=0,prd=1;
		while(n>0) {
			int d=n%10;
			sum+=d;
			prd*=d;
			n/=10;
		}
		if(sum==prd) {
			System.out.println("it is a spy no");
		}else {
			System.out.println("not a spy no");
		}
	}

}
