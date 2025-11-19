package string;import java.util.Scanner;

public class non {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a word:");
		String w=sc.next();
		int l=w.length();
		int count=0;
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				if(w.charAt(i)==w.charAt(j)) {
					count++;
				}
			}if(count==1) {
				System.out.println(w.charAt(i));
				break;
			}
			count=0;
		}
	}

}