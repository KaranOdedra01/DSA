class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        get(k,n,new ArrayList<>(),1,0);
        return ans;
    }

    public void get(int k,int n,List<Integer> temp,int num,int sum){
        if(sum == n && temp.size() == k){
            ans.add(new ArrayList(temp));
            return;
        }
        if(sum > n || num > 9){
            return;
        }

        temp.add(num);
        get(k,n,temp,num+1,sum + num);
        temp.remove(temp.size()-1);
        get(k,n,temp,num + 1,sum);

    }
}