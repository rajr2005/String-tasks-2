package string;
import java.util.Scanner;
public class cas {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a word:");
		String name=sc.next();
	
		System.out.println("uppercase= "+name.toUpperCase());
		System.out.println("lowercase= "+name.toLowerCase());

	}

}
