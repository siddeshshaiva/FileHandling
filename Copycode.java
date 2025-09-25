package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;

public class Copycode {
	public static void main(String[] args) {
		try(FileInputStream fin=new FileInputStream("C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\Copycode.java")){
			int x;
			while((x=fin.read())!=-1) {
				System.out.print((char)x);
			}
		}catch(IOException e) {
			System.out.println(e);
		}
	}

}
