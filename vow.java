package string;
import java.util.Scanner;

public class vow {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a word:");
		String word=sc.next();
		word=word.toLowerCase();
		
		int len=word.length();
		int vowel=0,cons=0;
		for(int i=0;i<len;i++) {
			char c=word.charAt(i);
			if(c>='a'&& c<='z') {
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
					vowel++;
				}else {
					cons++;
				}
			}
		}
		System.out.println(vowel+" Vowels");
		System.out.println(cons+" consonants");

	}

}
