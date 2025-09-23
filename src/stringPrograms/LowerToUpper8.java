package stringPrograms;

public class LowerToUpper8 {

	public static void main(String[] args) {
		String s="AbCD123";
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z') {
				int asc=ch;
				char ch1=(char)(asc-32);
				res=res+ch1;
			}else {
				res=res+ch;
			}
		}
			System.out.println(res);

	}

}

