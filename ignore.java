package string;
import java.util.Scanner;
public class ignore {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the line:");
		String line=sc.nextLine();
		System.out.println("checking first word:");
		String f=sc.nextLine();
		line=line.toLowerCase();
		f=f.toLowerCase();
		System.out.println(line.startsWith(f));
	}
}