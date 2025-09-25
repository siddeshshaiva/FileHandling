package FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CopyContent {
	public static void main(String[] args) throws Exception {
		FileInputStream fin=new FileInputStream("");
		FileOutputStream fout=new FileOutputStream("");
		int x;
		while((x=fin.read())!=-1) {
			System.out.println((char)x);
			Thread.sleep(1000);
			fout.write(x);
		}
		fout.flush();
		fin.close();
		fout.close();
		
	}

}
