class Solution {
    List<String> ans = new ArrayList<String>();
    public String findDifferentBinaryString(String[] nums) {
      
      get(nums.length,0,"",nums);
      return ans.get(0);
    }
    public void get(int n,int curr,String s,String[] cur){
      if(curr == n){
        boolean flag = false;
        for(String st : cur){
            if(st.equals(s)){
                flag = true;
                //break;
            }
           
        }
         if(!flag) ans.add(s);
         return;
      }

      get(n,curr+1,s+"0",cur);
      get(n,curr+1,s+"1",cur);
    }
}





