class Solution {
    public List<List<Integer>> combinationSum(int[] candidate, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        helper(candidate,target,0,curr,ans);
        return ans;
    }
    public void helper(int[] candidate,int target,int idx,List<Integer> curr,List<List<Integer>> ans){
        if(idx>=candidate.length)return;
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target<0)return;
        curr.add(candidate[idx]);
        helper(candidate,target-candidate[idx],idx,curr,ans);
        curr.remove(curr.size()-1);
        helper(candidate,target,idx+1,curr,ans);
    }
}