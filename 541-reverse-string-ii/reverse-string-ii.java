class Solution {
    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i += 2 * k) {
            int lf = i;
            int rt = Math.min(i + k - 1, arr.length - 1);
            while (lf < rt) {
                char temp = arr[lf];
                arr[lf] = arr[rt];
                arr[rt] = temp;
                lf++;
                rt--;
            }
        }
        return new String(arr);
    }
}