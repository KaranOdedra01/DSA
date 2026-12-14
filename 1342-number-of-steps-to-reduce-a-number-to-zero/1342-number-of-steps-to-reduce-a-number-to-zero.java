class Solution {

    public static int even(int temp,int c){
        if(temp <= 0){
            return c;
        }
        
            if(temp %2 == 0){
                return Solution.even(temp/2,++c);
               
            }
            else{
                return Solution.even(temp - 1,++c);
               
            }
        
    }
    public int numberOfSteps(int num) {
        return Solution.even(num, 0);
    }
}