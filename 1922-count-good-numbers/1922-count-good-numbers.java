class Solution {
    
    long mod = 1000000000+7;
    public int countGoodNumbers(long n) {
        long even = (n + 1) / 2;
        long odd = (n/2);

        long a =  power(5,even);
        long b =  power(4,odd);
        int res = (int) ((a * b) % mod);
        return res;
    }

    public long power(long a,long b){
        if(b == 0){
            return 1;
        }
        long half = power(a,b/2);
        long res = (half * half)%mod;
        if(b%2 != 0){
            res *= a;
        }
        return res % mod;
    }
}