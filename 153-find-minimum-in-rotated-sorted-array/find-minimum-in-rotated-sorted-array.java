class Solution {
    public int findMin(int[] nums) {
     

        int low = 0;
        int high = nums.length - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            // If middle is bigger than the right end, go RIGHT
            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } 
            // Otherwise, go LEFT (keep mid)
            else {
                high = mid;
            }
        }

        return nums[low];
    }
}

        
