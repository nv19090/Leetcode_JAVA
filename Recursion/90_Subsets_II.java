class Solution {
    public void subset(int[] nums, List<Integer> process,List<List<Integer>> result,int i,int n) {
        result.add(new ArrayList<>(process));
        for(int j=i;j<n;j++){
            if(j>i&&nums[j]==nums[j-1]) continue;
            process.add(nums[j]);
            subset(nums,process,result,j+1,n);
            process.remove(process.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int n=nums.length;
        List<Integer> process=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        Arrays.sort(nums);
        subset(nums,process,result,0,n);
        return result;
    }

}
