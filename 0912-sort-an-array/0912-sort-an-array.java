class Solution {
    public int[] sortArray(int[] nums) {

        mergesort(nums,0,nums.length-1);
        return nums;
        
    }
    void mergesort(int[] nums , int left , int right){
        if (left >= right) {
        return;
    }
        int mid = left + (right-left)/2;
        mergesort(nums,left,mid);
        mergesort(nums,mid+1,right);
        merge(nums,left,mid,right);

    }
    void merge(int[] nums , int left , int mid,int right){
        int[] temp = new int[right-left+1];
        
        int low = left;
        int high = mid+1;
        int i = 0;
        while(low<=mid && high<=right){
            if(nums[low]<=nums[high]){
                temp[i] = nums[low];
                low++;

            }else{
                temp[i] = nums[high];
                high++;
            }
            i++;

        }
        while(low<=mid){
            temp[i] = nums[low];
            low++;
            i++;

        }
        while(high<=right){
            temp[i] = nums[high];
            high++;
            i++;

        }
        for(int j = 0; j<temp.length;j++){
            nums[left+j] = temp[j];

        }


        
    }
}