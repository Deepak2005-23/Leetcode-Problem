public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = {3,1,0,2,4,5,7,8,9};
        int n = nums.length;
        int sum = 0;
        int total = n*(n+1)/2;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        System.out.println(total-sum);
    }
}
