class Solution {
    public void solve(String digits,StringBuilder process, List<String> result, int i, int n,String[] values) {
        if(i>=n) {
            result.add(process.toString());
            return;
        }
        int number=digits.charAt(i)-'0';
        String mappedval=values[number];
        for(int j=0;j<mappedval.length();j++){
            process.append(mappedval.charAt(j));
            solve(digits,process,result,i+1,n,values);
            process.deleteCharAt(process.length()-1);
        }
    }

    public List<String> letterCombinations(String digits) {
        String[] values = {"", "", "abc","def", "ghi", "jkl", "mno", "pqrs","tuv","wxyz"};
        List<String> result=new ArrayList<>();
        StringBuilder process=new StringBuilder();
        solve(digits,process,result,0,digits.length(),values);
        return result;
    }
}
