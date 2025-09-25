package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;

class CountVowels {
	public static void main(String[] args) {
		try (FileInputStream fin = new FileInputStream(
				"C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\FileReading.java")) {
			int vc = 0;
			int x;
			while ((x = fin.read()) != -1) {

				char ch = ((char) x);
				if ("aeiouAEIOU".indexOf(ch) != -1) {
					vc++;
				}

			}
			System.out.println("vowels is: "+vc);
		} catch (IOException e) {
			System.out.println(e);
		}

	}

}
