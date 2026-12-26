class Solution {
    public void solve(int[] candidates,List<Integer> process,List<List<Integer>> result,int target,int i,int n,int sum){
        if(target==sum){
            result.add(new ArrayList<>(process));
            return;
        }
        if(i==n||sum>target) return;
        process.add(candidates[i]);
        solve(candidates,process,result,target,i,n,sum+candidates[i]);
        process.remove(process.size()-1);
        solve(candidates,process,result,target,i+1,n,sum);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n=candidates.length;
        List<Integer> process=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        solve(candidates,process,result,target,0,n,0);
        return result;
    }
}
