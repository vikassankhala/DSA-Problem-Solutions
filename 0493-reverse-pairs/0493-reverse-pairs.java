class Solution {
    public int reversePairs(int[] nums) {
       return mergesort (nums , 0 , nums.length -1);
    }
    public int mergesort(int arr[] , int low , int high){
        int count =0;
            if(low >= high) return count;

            int mid = low +(high - low) /2;
            count +=mergesort(arr, low , mid);
            count+=mergesort(arr , mid +1 , high);
            count += countpair(arr,low , mid , high);
            merge(arr, low , mid , high);
            return count;
    }

    public void merge(int arr[], int low , int mid , int high){

            ArrayList<Integer> temp = new ArrayList<>();

            int left = low;
            int right = mid +1;

            while(left <= mid  && right <= high){
                if(arr[left] <= arr[right]){
                    temp.add(arr[left++]);
                }
                else{
                    temp.add(arr[right++]);
                }
            }

            while(left <= mid) temp.add(arr[left++]);
            while(right <= high) temp.add(arr[right++]);

            for(int i=low ;i <= high ;i++){
                arr[i] = temp.get(i -low);
            }
    }
    public int countpair(int arr[],int low ,int mid, int high ){
        int count =0;
        int right = mid +1;
        for(int i =low ;i<=mid;i++){
            while(right <= high && (long) arr[i] > 2L * arr[right]){
                right++;
            }
            count += (right - (mid +1));
        }
        return count;
    }
}