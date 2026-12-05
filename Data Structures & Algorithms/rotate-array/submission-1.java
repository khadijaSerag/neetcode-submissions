class Solution {
    public void rotate(int[] nums, int k) {
        
        for(int j = 0; j<k; j++){
            int right = nums.length-1;
            int buffer = nums[right];
            for(int i = 0; i<nums.length; i++){
                nums[right]= right == 0 ?  buffer : nums[right-1];
                right--;
            }
        }
        System.out.println(Arrays.toString(nums));
    }
}