class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<List<Integer>> output  = new HashSet<>();
        Arrays.sort(nums);

        for(int i = 0; i<nums.length-2; i++){
        
            int left = i+1;
            int right=nums.length-1;

            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0){
                    List<Integer> triplet = Arrays.asList(nums[i], nums[left], nums[right]);
                    Collections.sort(triplet);
                    output.add(triplet);
                    left++;
                    right--;
                }
                else if(sum<0){
                    left++;
                }
                else{
                    right--;
                }
                
            }
        }

        return new ArrayList<>(output);
    }
}
