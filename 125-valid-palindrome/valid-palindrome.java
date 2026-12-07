class Solution {
    public boolean isPalindrome(String s) {
        int i=0,j=s.toCharArray().length,k=0;
        char [] arr=s.toLowerCase().toCharArray();
        char [] arr1=new char [s.toCharArray().length];

        for(i=0;i<j;i++){
            if((arr[i]>='a' && arr[i]<='z') || (arr[i]>='0' && arr[i]<='9') ){
                arr1[k++]=arr[i];
            }
        }
        i=0;
        j=k-1;
        while(i<j){
            if(arr1[i]!=arr1[j]){
                return false;
            }
            i++;j--;
        }
        return true;
    }
}