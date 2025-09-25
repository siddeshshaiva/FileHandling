package FileHandling;
import java.io.File;
import java.io.FileOutputStream;
public class FileReading {
	public static void main(String[] args) {
		try {
			File file=new File("src/FileHandling/SimpleFile.txt");
			FileOutputStream fos=new FileOutputStream(file);
			System.out.println("File Created");
			fos.write('a');
			fos.write('b');
			System.out.println("data Added");			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}



