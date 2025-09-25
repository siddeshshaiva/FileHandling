package FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileReadingAndWritting {
	public static void main(String[] args) {
		File file=new File("src/FileHandling/FileReadingAndWritting.java");
		File file2=new File("Example.txt");
		try {
			FileInputStream fis=new FileInputStream(file);
			FileOutputStream fos=new FileOutputStream(file2);
			int data=0;
			while((data=fis.read())!=-1) {
				fos.write(data);
				System.out.println((char)data);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
