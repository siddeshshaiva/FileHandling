package FileHandling;

import java.io.File;
import java.io.IOException;

public class SimpleFile {
	public static void main(String[] args)  throws IOException{
		File  file=new File("src/FileHandling/SimpleFile.txt");
//		file.createNewFile();
//		System.out.println(file.exists());
//		System.out.println("file.created");
//		System.out.println(file.canExecute());
//		System.out.println(file.canRead());
//		System.out.println(file.canWrite());
//		System.out.println(file.delete());
//		System.out.println(file.getAbsolutePath());
//		System.out.println(file.getName());
//		System.out.println(file.getParent());
//		System.out.println(file.getPath());
//		System.out.println(file.getTotalSpace());
//		System.out.println(file.getUsableSpace());
//		System.out.println(file.isHidden());
		try {
			file.createNewFile();
			if(file.exists())
				System.out.println("File already Exists");
			else
				System.out.println("File Created Now");
		
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
