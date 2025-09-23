package NumberPrograms;

public class XylemOrPhloem {

	public static void main(String[] args) {
		int n=12345, is=0;
		int l=n%10;
		n/=10;
		while(n>9) {
			int d=n%10;
			is+=d;
			n/=10;
		}
       int os=n+l;
       if(is==os) System.out.println("Xylem ");
       else System.out.println("Phloem ");
	}

}
