class Solution {
    public void result(StringBuilder process,List<String> result,int n, int i,int count,int left,int right){
        if(i==count){
            result.add(process.toString());
            return;
        }
        if (left < n) {
            process.append('(');
            result(process, result, n, i + 1, count, left + 1, right);
            process.deleteCharAt(process.length() - 1);
        }
        if (right < left) {
            process.append(')');
            result(process, result, n, i + 1, count, left, right + 1);
            process.deleteCharAt(process.length() - 1);
        }      
    }
    public List<String> generateParenthesis(int n) {
        StringBuilder process=new StringBuilder();
        List<String> result=new ArrayList<>();
        result(process,result,n,0,2*n,0,0);
        return result;
    }
}
