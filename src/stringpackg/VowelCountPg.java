package stringpackg;

import java.util.Scanner;

public class VowelCountPg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String: ");
        String st = sc.nextLine();

        char[] c = st.toCharArray();
        int vowelCount = 0;

        for (char temp : c) {
            if (temp == 'a' || temp == 'e' || temp == 'i' || temp == 'o' || temp == 'u') 
            {
                vowelCount++;
            }
        }

        // Output
        System.out.println("Vowel Count = " + vowelCount);
    }
}