class Solution {
    public int addDigits(int num) {
        
        while(num/10 != 0){
            num = sum(num);
        }
        return num;
    }
    public int sum(int n){
        if(n <= 0){
            return 0;
        }
        return (n%10) + sum(n/10);
    }
}