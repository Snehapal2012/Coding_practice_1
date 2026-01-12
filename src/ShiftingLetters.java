public class ShiftingLetters {


        public static String shiftingLetters(String s, int[] shifts) {
            int shift = 0;
            char[] ch = s.toCharArray();

            for (int i = shifts.length - 1; i >= 0; i--) {
                shift = (shift + shifts[i]) % 26;
                ch[i] = (char) ((ch[i] - 'a' + shift) % 26 + 'a');
            }

            return new String(ch);
        }

        public static void main(String[] args) {
            String s = "abc";
            int[] shifts = {3, 5, 9};

            String result = shiftingLetters(s, shifts);
            System.out.println("Shifted string: " + result); // Output: rpl
        }


}
