class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            int num = i;
            boolean div = true;
            while (num > 0) {
                int digit = num % 10;
                if (digit == 0 || i % digit != 0) {
                    div = false;
                    break;
                }
                num = num / 10;
            }
            if (div) {
                ans.add(i);
            }
        }

        return ans;
    }
}
