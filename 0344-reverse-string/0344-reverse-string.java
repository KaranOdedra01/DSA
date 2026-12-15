class Solution {

    public void reverse(char[] s, int left,int right){
       

        if(left >= right){
            return;
        } 
        char temp = s[right];
        s[right] = s[left];
        s[left] = temp;

        reverse(s,left+1,right-1);
    }
    public void reverseString(char[] s) {
        reverse(s,0,s.length-1);


        
    }
}




