package stringPrograms;

public class MaxLengthWord {
	
	public static void main() {
		
	  String s="java is a programming language";
	  String s1[]=s.split(" ");
	  String max=s1[0];
	  for(int i=0;i<s1.length;i++) {
		  String word=s1[i];
		  if(word.length()>max.length()) max=word;
	}
    System.out.println();
}
}