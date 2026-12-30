class Solution {
    public int[] countBits(int n) {
        int[] arr = new int[n+1];
        for(int i=0; i<=n; i++) {
            int temp = i;
            int count = 0;
            while(temp > 0) {
                int dig = temp % 2;
                if(dig == 1) {
                    count++;
                }
                temp = temp / 2;
            }
            arr[i] = count;
        }
        return arr;
    }
}