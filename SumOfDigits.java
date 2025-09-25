package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;

class SumOfDigits {
    public static void main(String[] args) {
        try (FileInputStream fin = new FileInputStream(
                "C:\\Users\\sidde\\eclipse-workspace\\siddesh\\NUmberSystem\\src\\Numbers\\ArraySort.java")) {

            int x;
            int sum = 0;

            while ((x = fin.read()) != -1) {
                char ch = (char) x;

                if (Character.isDigit(ch)) {
                    sum += (ch - '0'); 
                }
            }

            System.out.println("Sum of digits in file: " + sum);

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}

