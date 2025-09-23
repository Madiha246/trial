package PatternProgramming;

public class CharG32 {

	public static void main(String[] args) {

		for(int i=1;i<=7;i++) {
			for(int j=1;j<=6;j++) {
		if((i>=2&&j==1)||(i==7&&j!=5)||(j==6&&i!=3&&i!=1)
				||(j==4&&i!=3&&i!=2)||(i==4&&j!=2&&j!=3))
			System.out.print("* ");
		else 
			System.out.print("  ");
		}
		
      System.out.println();
	}

}}
