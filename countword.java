package string;import java.util.Scanner;

public class countword {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter a line:");
		String line=sc.nextLine();
		int len=line.length();
		
		int count=1;
		for(int i=0;i<len;i++) {
			char c=line.charAt(i);
			if(c==' ') {
				count++;
			}
		}
		System.out.println(count);
	}

}
