class Solution {
    public String simplifyPath(String path) {
        Stack<String>st=new Stack<>();
        String []s=path.split("/");
        for(int i=0;i<s.length;i++){
            if(s[i].equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
                continue;
            }else if(s[i].equals(".")||s[i].equals("")){
                continue;
            }else{
                st.push(s[i]);
            }
        }
        if(st.isEmpty()) return"/";
        String res="";
        for(String p:st){
            res+="/";
            res+=p;
        }
        return res;
    }
}