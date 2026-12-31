class Solution {
    List<String> res = new ArrayList<>();
   String[] dig = {
         "",
         "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
   };
    public List<String> letterCombinations(String digits) {
        get(digits,0,"");
        return res;
    }

    public void get(String s,int i,String c){
        if(s.length() == i){
            res.add(c);
            return;
        }
      
        String temp = dig[s.charAt(i) - '0'];
        // System.out.println(temp);
        for(int j = 0;j < temp.length();j++){
            get(s,i+1,c+temp.charAt(j));
        }
        
    }
}