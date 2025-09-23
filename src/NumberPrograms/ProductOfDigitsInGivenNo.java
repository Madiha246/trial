package NumberPrograms;

public class ProductOfDigitsInGivenNo {

	public static void main(String[] args) {
		int n=123, prd=1;
		while(n>0) {
			int d=n%10;
			prd*=d;
			n/=10;
		}
		System.out.println(prd);
	}

}
