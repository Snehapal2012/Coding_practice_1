import java.util.Scanner;

public class ReverseWordInString {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String s= scanner.nextLine();
        ReverseWordInString rs=new ReverseWordInString();
        System.out.println(rs.reverseWords(s));

        }
    public String reverseWords(String s) {
        String[] words=s.split(" +");
        StringBuilder sb=new StringBuilder();
        for(int i= words.length-1;i>=0;i--){
            sb.append(words[i]);
            if(i!=0) {
                sb.append(" ");
            }        }
        return sb.toString().trim();
    }
}
