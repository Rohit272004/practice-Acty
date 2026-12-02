import java.util.*;
public class ValidAnagram{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str1= sc.nextLine();
        String str2 = sc.nextLine();
        boolean validAnagram = true ;
        if(str1.length() != str2.length()) {
            validAnagrm = false ;
            return ;
        }

        int [] charCount = new int[26];
        for(int i = 0 ; i < str1.length ; i++){
            charCount[str1.charAt(i) - 'a']++;
            charCount[str2.charAt(i) - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) {
                validAnagram = false;
                break;
            }
        }

        System.out.println(validAnagram ? "Anagram" : "Not Anagram");
    }
}