package stringPrograms;

public class Palindrome3 {

	public static void main(String[] args) {
		String s="java"; char temp;
				String s1="";
		char ch[] =s.toCharArray();
		
		int i=0;int j=s.length()-1;
		while(i<j) {
		temp=ch[i];
		ch[i]=ch[j];
		ch[j]=temp;
		i++;
		j--;
		s1+=ch[j];
		}
		System.out.println(s1);

	}

}
