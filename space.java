package string;
import java.util.Scanner;

public class space {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the word with space:");
		String word=sc.nextLine();
		String w="";
		int l=word.length();
		for(int i=0;i<l;i++) {
			char c=word.charAt(i);
			if(c!=' ') {
				w=w+c;
			}
		}
		System.out.println("Word without spaces:"+w);
	}

}
