class Solution {
    public int integerReplacement(int n) {
        return number(n,0);
    }
    public int number(long n,int c){
        if(n <= 1) return c;
        if(n%2 == 0) return number(n/2, c+1);
        else return Math.min(number(n + 1 , c+1), number(n-1 , c+1));
    }
}