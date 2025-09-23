package stringPrograms;

public class SeparateAlphaNumANDJoin {

	public static void main(String[] args) {
		String s="A1B2C3".toLowerCase();
		String alpha="", num="";
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			if(ch>='a'&&ch>='z') {
				 alpha = alpha+ ch;
			}
			else if(ch>='0'&& ch>='9') {
			    num=num+ch;
			}
			
		}
		System.out.println(alpha+num);

	}

}
