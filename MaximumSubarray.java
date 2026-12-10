public class MaximumSubarray {
    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        
        for(int i=0;i<nums.length;i++){

            int temp = currentSum + nums[i];

            if(temp < nums[i]){
                currentSum = nums[i];
            }else{
                currentSum = temp;
            }
            if(maxSum < currentSum){
                maxSum = currentSum;
            }
        }
        System.out.println(maxSum);
    }
}
