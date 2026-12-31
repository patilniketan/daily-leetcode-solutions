class Solution {
    public int numberOfArithmeticSlices(int[] arr) {
        int n=arr.length;
        if(n<3){
            return 0;
        }
        int diff=arr[1]-arr[0];
        int count=2;
        int ans=0;
        for(int i=1;i<n-1;i++){
            int temp=arr[i+1]-arr[i];
            if(temp==diff){
                count++;
            }else{
                ans+=(count-1)*(count-2)/2;
                diff=temp;
                count=2;
            }
        }
        ans+=(count-1)*(count-2)/2;
        return ans;
    }
}