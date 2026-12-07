class Solution {
    public void rotate(int[] nums, int k) {

        if(k==0 || k==nums.length) return;

        int [] copy = new int [nums.length];

        for(int i=0;i<nums.length;i++){
            copy[i]=nums[i];
        }

        k=k%nums.length;
        int i=k,index=0;

        while(i>0){
            nums[index++]=copy[nums.length-i];
            i--;
        }

        i=0;

        while(i<nums.length-k){
            nums[index++]=copy[i];
            i++;
        }
        
    }
}