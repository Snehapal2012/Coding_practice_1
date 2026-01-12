public class FrequencyOfCharacter_Array {
    public static void main(String[] args) {
        String str="Java Concept Of The Day";
        str=str.toLowerCase();

        char[] ch=str.toCharArray();
        int[] ar=new int[str.length()];
        for(int i=0;i<str.length();i++){
            ar[i]=1;
            for(int j=i+1;j<str.length();j++){
                if(ch[i]==ch[j]) {

                    ar[i]++;
                    ch[j]='o';
                }
            }
        }
        for(int i=0;i<ar.length;i++){
            if(ch[i]!=' ' && ch[i]!='o') {
                System.out.println(ch[i] + "=" + ar[i]);
            }
        }


    }
}
