class Solution {
    public int hammingWeight(int n) {

     String st="";
     while(n>0){
        int rem=n%2;
        st=rem+st;
        n=n/2;

     }
     int count=0;
     for(int i=0;i<st.length();i++){
        if(st.charAt(i)=='1'){
            count++;
        }
     }
     return count;
    }
}