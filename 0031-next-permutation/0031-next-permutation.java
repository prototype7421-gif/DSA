class Solution {
    public void nextPermutation(int[] nums) {
        int index =-1;
          int n = nums.length;
        int left=0;
        int right=n-1;
       

        for(int i = n-2;i>=0;i--){
               if(nums[i]<nums[i+1]){
                index = i;
                break;
               }
        }
         if(index == -1){
            while(left<right){
                index = nums[left];
                nums[left]=nums[right];
                nums[right]=index;
                left++;
                right--;
            }
            return ;
        }
        for(int i =n-1;i>=0;i--){
            if(nums[i]>nums[index]){
                int temp = nums[i];
                nums[i]=nums[index];
                nums[index]=temp;
                break;
            }
        }
           left = index+1;
           right=n-1;
           while(left<right){
              int  temp1= nums[left];
                nums[left]=nums[right];
                nums[right]=temp1;
                left++;
                right--;
        }
    }
}