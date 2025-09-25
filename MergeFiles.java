package FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

class MergeFiles {
    public static void main(String[] args) {
      
        String[] sourceFiles = {
            "C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\CopyContent.java",
        		"C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\CountPalindromes.java",
        		"C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\CountVowels.java"
        };

        
        String destFile = "C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\MergedFile.txt";

        try (FileOutputStream fout = new FileOutputStream(destFile)) {
            for (String file : sourceFiles) {
                try (FileInputStream fin = new FileInputStream(file)) {
                    int x;
                    while ((x = fin.read()) != -1) {
                        fout.write(x);
                    }
                    fout.write('\n'); 
                }
            }
            System.out.println("Files merged successfully into: " + destFile);
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}

