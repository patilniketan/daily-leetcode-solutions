class Solution {
    public int hIndex(int[] arr) {
        int high=arr.length-1;
        int h=0;
        int low=0;
        while(high>=low){
            int mid=low+(high-low)/2;
            if(arr[mid]>=arr.length-mid){
                h=arr.length-mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return h;
    }
}