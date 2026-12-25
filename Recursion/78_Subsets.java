class Solution {
    public void subset(int[] nums,int n,int i,List<Integer> process,List<List<Integer>> result){
        if(i==n){
            result.add(new ArrayList<>(process));
            return;
        }
        subset(nums,n,i+1,process,result);
        process.add(nums[i]);
        subset(nums,n,i+1,process,result);
        process.remove(process.size()-1);

    }
    public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
        List<Integer> process=new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        subset(nums,n,0,process,result);
        return result;
    }
}
