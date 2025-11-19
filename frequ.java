package string;import java.util.Scanner;

public class frequ {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string:");
		String word=sc.next();
		int l=word.length();
		int count=0;
		boolean r=false;
		for(int i=0;i<l;i++) {
			for(int j=0;j<=i-1;j++) {
				if(word.charAt(i)==word.charAt(j)) {
					r=true;
				}
			}
				if(r==false) {
			for(int k=0;k<l;k++) {
					if(word.charAt(i)==word.charAt(k)) {
						count++;
					}
			}
			
			System.out.print(word.charAt(i)+""+count);
			count=0;
			}
			r=false;
		
	}
	}
}
