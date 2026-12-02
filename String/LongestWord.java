import java.util.*;

public class LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        int start = 0;
        int maxStart = 0;
        int maxLength = 0;

        for (int i = 0; i <= str.length(); i++) {

            if (i == str.length() || str.charAt(i) == ' ') {

                int length = i - start;

                if (length > maxLength) {
                    maxLength = length;
                    maxStart = start;
                }

                start = i + 1;
            }
        }

        String longest = str.substring(maxStart, maxStart + maxLength);

        System.out.println(longest);
    }
}