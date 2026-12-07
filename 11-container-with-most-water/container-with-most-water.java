class Solution {
    public int maxArea(int[] height) {

        int i=0,j=height.length-1,maxcapacity=Integer.MIN_VALUE;

        while(i<j){
            if(height[i]<=height[j]){
                int capacity=(j-i)*height[i];
                if(capacity>maxcapacity){
                    maxcapacity=capacity;
                }
                i++;
            }
            if(height[i]>height[j]){
                int capacity=(j-i)*height[j];
                if(capacity>maxcapacity){
                    maxcapacity=capacity;
                }
                j--;
            }
        }
        return maxcapacity;
        
    }
}