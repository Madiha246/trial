package PatternProgramming;

public class NumberPattern3 {

	public static void main(String[] args) {
        int n=4,num=1;
		for(int i=1;i<=n;i++) {
	   for(int j=1;j<=n;j++) {
		   if(num<=9)
				System.out.print(num++ +"  ");
		   else
			   System.out.print(num++ +" ");
			}
	System.out.println();
	}

}
}