
public class LongestPrefix {

    public static String longestCommonPrefix(String[] a) {

        if (a.length == 0) {
            return "";
        }

        String result = "";
        int currIndex = 0;

        while (true) {

            for (int i = 0; i < a.length - 1; i++) {

                if (currIndex >= a[i].length() ||
                    currIndex >= a[i + 1].length() ||
                    a[i].charAt(currIndex) != a[i + 1].charAt(currIndex)) {

                    return result;
                }
            }

            result += a[0].charAt(currIndex);
            currIndex++;
        }
    }

    public static void main(String[] args) {

        String[] a = {"flower", "flow", "flight"};

        String answer = longestCommonPrefix(a);

        System.out.println("Longest Common Prefix: " + answer);
    }
}
