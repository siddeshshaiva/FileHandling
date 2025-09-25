package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;

class CountPalindromes {
    public static void main(String[] args) {
        try (FileInputStream fin = new FileInputStream(
                "C:\\Users\\sidde\\eclipse-workspace\\siddesh\\FileHandling\\src\\FileHandling\\FileReading.java")) {

            int x;
            String word = "";
            int palindromeCount = 0;

            while ((x = fin.read()) != -1) {
                char ch = (char) x;

                if (Character.isLetterOrDigit(ch)) {
                    word += ch;  
                } else {
                    if (!word.isEmpty()) {
                        if (isPalindrome(word)) {
                            palindromeCount++;
                            System.out.println("Palindrome found: " + word);
                        }
                        word = ""; // reset for next word
                    }
                }
            }

            // check last word if file doesn't end with space
            if (!word.isEmpty() && isPalindrome(word)) {
                palindromeCount++;
                System.out.println("Palindrome found: " + word);
            }

            System.out.println("Total Palindromes in file: " + palindromeCount);

        } catch (IOException e) {
            System.out.println(e);
        }
    }

  
    private static boolean isPalindrome(String str) {
        int i = 0, j = str.length() - 1;
        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}

