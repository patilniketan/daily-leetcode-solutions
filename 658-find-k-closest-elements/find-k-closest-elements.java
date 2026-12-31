class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> m=new ArrayList<>();
        int left=0;
        int n=arr.length;
        int right=n-1;
        while(left<=right){
            int mid=left+(right-left)/2;

            if(arr[mid]>x){
                right=mid-1;
            }else if(arr[mid]<x){
                left=mid+1;
            }else{
                left=mid;
                right=mid-1;
                break;
            }
        }
        int l=right;
        int r=left;
        while(k>0){
            if(l<0){
                m.add(arr[r]);
                r++;
            }else if(r>=n){
                m.add(arr[l]);
                l--;
            }else if(Math.abs(arr[l]-x)<=Math.abs(arr[r]-x)){
                m.add(arr[l]);
                l--;
            }else{
                m.add(arr[r]);
                r++;
            }
            k--;
        }
        Collections.sort(m);
        return m;
    }
}