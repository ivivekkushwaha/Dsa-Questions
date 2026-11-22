class Solution {
    public int singleNonDuplicate(int[] arr) {
        int n= arr.length, st=0, end = n-1;
        if(n==1)return arr[0];
        while(st<=end){
            int mid =st+(end-st)/2;
            if((mid == 0 || arr[mid]!=arr[mid-1]) && (mid == n-1 || arr[mid]!=arr[mid+1])){
                return arr[mid];
            }
            if(mid%2==0){
                if(arr[mid] == arr[mid+1]){
                    st=mid+1;
                }else{
                    end = mid-1;
                }
            }else{
                if(arr[mid] == arr[mid-1]){
                    st=mid+1;
                }else{
                    end = mid-1;
                }
            }
        }
        return 0;
    }
}