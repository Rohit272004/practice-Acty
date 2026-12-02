import java.util.*;
public class Palindrome{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int start = 0 ; end = str.length() -1 ;
        boolean palindrome ;
        for(int i = 0 ; i < str.length()/2 ; i++ ){
            if(str.charAt(start) ! = str.charAt(end)) {
                palindrome = false ;
                break;
            }
            start++; end--;
        }
        
    }
}