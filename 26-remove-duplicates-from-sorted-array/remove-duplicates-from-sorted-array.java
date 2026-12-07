class Solution {
    public int removeDuplicates(int[] nums) {
        int k=0;
        Set <Integer> set = new HashSet<>();

        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i])){
                nums[k++]=nums[i];
            }

            set.add(nums[i]);
        }
        return k;
    }
}