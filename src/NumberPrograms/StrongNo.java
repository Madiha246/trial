package NumberPrograms;

public class StrongNo {

	public static void main(String[] args) {
		int n=145,sum=0,copy=n;
		while(n>0) {
			int d=n%10; 
			int fact=1;
			for(int i=d;i>=1;i--) {
				fact=fact*i;
			}
			sum=sum+fact;
			n=n/10;
		}
		if(copy==sum)
			System.out.println("Strong no");
		else
			System.out.println("not a strong no");
	}

}
