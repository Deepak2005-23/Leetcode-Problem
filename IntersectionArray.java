
import java.util.*;

public class IntersectionArray {
    public static void main(String[] args) {

        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set1.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i++) {
            set2.add(nums2[i]);
        }

        set1.retainAll(set2);

        int[] arr = new int[set1.size()];

        int j = 0;

        for (int element : set1) {
            arr[j] = element;
            j++;
        }

        System.out.println(Arrays.toString(arr));
    }
}
