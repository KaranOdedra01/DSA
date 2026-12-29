class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        gene(n,0,0,"");
        return ans;
    }
    public void gene(int n,int c1,int c2,String s){
        if(c1 == c2 && c1 == n){
            ans.add(s);
            return;
        }
        if(c1 < c2 || c1 > n || c2 > n) return;

        gene(n,c1+1,c2, s + "(");
        gene(n,c1,c2+1,s +")");
    }
}