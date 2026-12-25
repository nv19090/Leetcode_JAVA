class Solution {
    public void StringP(String s,StringBuilder process,List<String> result,int i,int n){
        if(i==n){
            result.add(process.toString());
            return;
        }
        char ch=s.charAt(i);
        if(Character.isDigit(ch)){
            process.append(ch);
            StringP(s,process,result,i+1,n);
            process.deleteCharAt(process.length() - 1);
        }else{
            process.append(Character.toLowerCase(ch));
            StringP(s,process,result,i+1,n);
            process.deleteCharAt(process.length() - 1);
            process.append(Character.toUpperCase(ch));
            StringP(s,process,result,i+1,n);
            process.deleteCharAt(process.length() - 1);
        }
    }
    public List<String> letterCasePermutation(String s) {
        int n=s.length();
        StringBuilder process = new StringBuilder();
        List<String> result=new ArrayList<>();
        StringP(s,process,result,0,n);
        return result;
    }
}
