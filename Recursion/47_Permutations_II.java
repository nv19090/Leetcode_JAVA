class Solution {
    public void solve(int[] nums,List<Integer> process,List<List<Integer>> result,boolean[] used,int n){
        if(process.size()==n){
            result.add(new ArrayList<>(process));
            return;
        }
        for(int i=0;i<n;i++){
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue; //To Skip Duplicates
            if(used[i]) continue;            
            used[i]=true;
            process.add(nums[i]);
            solve(nums,process,result,used,n);
            process.remove(process.size()-1);
            used[i]=false;
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        int n=nums.length;
        List<Integer> process=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        Arrays.sort(nums);
        boolean[] used=new boolean[n];
        solve(nums,process,result,used,n);
        return result;
    }
}
