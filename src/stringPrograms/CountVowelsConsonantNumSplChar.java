package stringPrograms;

public class CountVowelsConsonantNumSplChar {

	public static void main(String[] args) {
		
	  int v=0, c=0,sc=0,n=0;
		String s="Java@123".toLowerCase();
		for(int i=0;i<s.length();i++) {
		    char ch=s.charAt(i);
		    if(ch>='a'&& ch<='z') {
		    	if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') 
		    	    v++;
		    	    else c++;
		    } else if(ch>='0'&&ch<='9')
		    	n++;
		    else 
		    	sc++;
		    	
		 }
		 System.out.println("vowels are "+v);
		 System.out.println("consonants are "+c);
		 System.out.println("special character are "+sc);
		 System.out.println("numbers are "+n);
		
		}
	}


