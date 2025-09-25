package FileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileReadWrite {
	public static void main(String[] args) {
		File file=new File("Example.txt");
		try {
			FileOutputStream fos=new FileOutputStream(file);
			fos.write('a');
			fos.write('b');
			fos.write('c');
			System.out.println("data stored.....");
			fos.close();			
			FileInputStream fis=new FileInputStream(file);
			int data=0;
			while((data=fis.read())!=-1)
				System.out.println((char)data);
			fos.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
