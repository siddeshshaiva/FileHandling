package FileHandling;

import java.io.File;
import java.io.FileInputStream;

public class ReadData {
	public static void main(String[] args) {
		try {
			File file=new File("text.txt");
			FileInputStream fiss=new FileInputStream(file);
			System.out.println(file.length());
			int x=0;
			while((x=fiss.read())!=-1) {
				System.out.println((char)x);
			}
	}catch(Exception e) {
		e.printStackTrace();
	}
	}
}
