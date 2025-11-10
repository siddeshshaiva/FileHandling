package json;

import java.util.Scanner;

public class Serialization {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter string");
		String str=sc.next();
		String append="";
		append="123"+str+"Bangalore";
		System.out.println("Encrypted String: "+append);
		
		String decrypt=append.substring(3,7);
		System.out.println(decrypt);
		
		
		
		
		
	}

}
