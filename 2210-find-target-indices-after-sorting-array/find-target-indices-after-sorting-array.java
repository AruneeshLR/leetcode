class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {

        List<Integer> ans = new ArrayList<>();

        Arrays.sort(nums);

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {

                // Check left side
                int i = mid;

                while (i >= 0 && nums[i] == target) {
                    i--;
                }

                // Add all target indices
                for (int j = i + 1; j < nums.length && nums[j] == target; j++) {
                    ans.add(j);
                }

                return ans;

            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}