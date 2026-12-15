public class ValidPalindrome {
    public static void main(String[] args) {

        String s = "A man, a plan, a canal: Panama";

        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        int low = 0;
        int high = s.length() - 1;

        while (low < high) {

            if (s.charAt(low) != s.charAt(high)) {
                System.out.println("false");
                return;
            }

            low++;
            high--;
        }

        System.out.println("true");
    }
}