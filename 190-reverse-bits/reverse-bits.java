class Solution {
    public int reverseBits(int n) {
        ArrayList<Integer> arr = new ArrayList<>();
        int count = 0;
        while (count < 32) {
            int dig = n % 2;
            if (dig < 0) {
                dig = 1;
            }
            arr.add(dig);
            n = n >>> 1;
            count++;
        }
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            ans = ans * 2 + arr.get(i);
        }
        return ans;
    }
}