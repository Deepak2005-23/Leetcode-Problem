import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {

        String[] s = {"h", "e", "l", "l", "o"};

        int low = 0;
        int high = s.length - 1;

        while (low < high) {

            String temp = s[low];

            s[low] = s[high];

            s[high] = temp;

            low++;
            high--;
        }

        System.out.println(Arrays.toString(s));
    }
}