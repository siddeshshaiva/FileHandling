package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
	public static void main(String[] args) throws IOException {
		FileReader fr=new FileReader("C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\FileReading.java");
		BufferedReader br= new BufferedReader(fr);
		String str;
		while((str=br.readLine())!=null) {
			System.out.println(str);
		}

		
	}

}
