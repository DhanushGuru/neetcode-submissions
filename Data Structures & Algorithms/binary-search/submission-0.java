class Solution {
    public int search(int[] nums, int target) {
     int l = 0;
     while(l < nums.length){
        if(nums[l] == target){
            return l;
        }
        l++;
     }   
     return -1;
    }
}
