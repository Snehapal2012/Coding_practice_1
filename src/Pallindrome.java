import java.util.stream.IntStream;

public class Pallindrome {
    public static void main(String[] args) {
        String str="ROTATOR";
        Boolean isPalindrome= IntStream.range(0,str.length()/2).noneMatch(i->str.charAt(i)!=str.charAt(str.length()-i-1));
        if (isPalindrome){
            System.out.println(str+" is Palindrome");
        }else System.out.println(str+" is not Palindrome");
    }
}
