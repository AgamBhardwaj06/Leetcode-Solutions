class Solution {
    public String decodeString(String s) {
        Stack<StringBuilder>str_st=new Stack<>();
        Stack<Integer>count_st=new Stack<>();
        StringBuilder res=new StringBuilder();
        int k=0;
        res.append("");
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                k=k*10+(ch-'0');
            }else if(ch=='['){
                count_st.push(k);
                str_st.push(res);
                k=0;
                res=new StringBuilder();
            }else if(ch==']'){
                int times=count_st.pop();
                StringBuilder prev=str_st.pop();
                while(times!=0){
                    prev.append(res);
                    times--;
                }
                res=prev;
            }else{
                res.append(ch);
            }
        }
        return res.toString();
    }
}