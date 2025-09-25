package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;

class CountWords {
    public static void main(String[] args) {
        try (FileInputStream fin = new FileInputStream(
                "C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\FileReading.java")) {

            int wordCount = 0;
            int x;
            boolean space = true;

            while ((x = fin.read()) != -1) {
                char ch = (char) x;

                if (Character.isWhitespace(ch)) {
                    space = true;
                } else {
                    if (space) {
                        wordCount++;
                        space = false;
                    }
                }
            }

            System.out.println("Words in file: " + wordCount);

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}


