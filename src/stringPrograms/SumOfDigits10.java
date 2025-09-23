package stringPrograms;

public class SumOfDigits10 {

	public static void main(String[] args) {
		String s="AbCD123";
		int sum=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='0' && ch<='9') {
				int asc=ch;
				sum=sum+(asc-48);
			
		}
		}
			System.out.println(sum);

	}

}


