
public class VaildAnagram {
    public static void main(String[] args) {
        String a = "anagram";
        String b = "nagaram";

        if(a.length()!=b.length()){
            System.out.print("False");
        }
        int[] count = new int[26];
        for(int i=0;i<a.length();i++){
            count[a.charAt(i)-'a']++;
            count[b.charAt(i)-'a']--;
        }

        for(int i=0;i<count.length;i++){
            if(count[i]!=0){
                System.out.println("False");
            }
        }
        System.out.println("True");

        // char[] s = a.toCharArray();
        // char[] e = b.toCharArray();

        // Arrays.sort(s);
        // Arrays.sort(e);

        // System.out.print(Arrays.equals(s,e));
    }
}
