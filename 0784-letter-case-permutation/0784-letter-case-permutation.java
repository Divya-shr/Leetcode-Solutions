class Solution {
    public List<String> letterCasePermutation(String s) {
        return helper(s,0,new StringBuilder(),new ArrayList<>());
    }
    public static List<String> helper(String s,int index,StringBuilder sb,List<String>ans){
        if(sb.length()==s.length()){
            ans.add(sb.toString());
            return ans;
        }
        char c=s.charAt(index);
        if(Character.isLetter(c)){
            sb.append(Character.toLowerCase(c));
            helper(s,index+1,sb,ans);
            sb.deleteCharAt(sb.length()-1);

            sb.append(Character.toUpperCase(c));
            helper(s,index+1,sb,ans);
            sb.deleteCharAt(sb.length()-1);
        }else{
            sb.append(c);
            helper(s,index+1,sb,ans);
            sb.deleteCharAt(sb.length()-1);
        }
        return ans;
    }
}