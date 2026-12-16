
public class rasecar {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";

        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                continue;
            }
            if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
                continue;
            }
            char first = Character.toLowerCase(s.charAt(left));
            char last = Character.toLowerCase(s.charAt(right));
            if (first != last) {
                System.out.println(false);
                return;
            }
            left++;
            right--;
        }
        System.out.println(true);
    }
}
