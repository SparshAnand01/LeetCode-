class Solution {
    public int minMoves2(int[] nums) {

        Arrays.sort(nums);

        int median = nums[nums.length / 2];
        long move = 0;
        for (int num : nums) {
            move+= Math.abs(num - median);
        }
     
     
      return (int) move;
    }
}