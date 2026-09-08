class Solution {
    public int reverseDegree(String s) {
        int sum=0,k=1; 
        for(char i:s.toCharArray()){
            int rev = 27 - (i-'a'+1);
            sum = sum+rev*k;
            k++;
        }
    return sum;
    }
}