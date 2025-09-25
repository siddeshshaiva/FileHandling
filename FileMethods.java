package FileHandling;

import java.io.File;

public class FileMethods {
	public static void main(String[] args)throws Exception {
		File f=new File("c:\\python");
		System.out.println(f.exists());
		f.mkdir();
		System.out.println(f.exists());
		
	}

}
