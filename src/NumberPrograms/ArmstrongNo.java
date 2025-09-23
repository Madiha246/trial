package NumberPrograms;

public class ArmstrongNo {

	public static void main(String[] args) {
		int n=153,count=0;
		int temp=n,sum=0;
		while(n>0) {
			n=n/10;
			count++;
		}
	  // System.out.println(count);
	   n=temp;
	   while(n>0) {
		   int d=n%10;
		   int fact=1;
		   for(int i=1;i<=count;i++) {
			   fact=fact*d;
		   }
		   sum=sum+fact;
		   n=n/10;
		}
	  if(temp==sum) 
		  System.out.println("Armstrong no");
	  else
		  System.out.println("not armstrong no");
	
	}	
}
