class FreqStack {
    HashMap<Integer,Integer>freq_map;
    HashMap<Integer,Stack<Integer>>freq_stack;
    int maxFreq;
    public FreqStack() {
        freq_map=new HashMap<>();
        freq_stack=new HashMap<>();
        maxFreq=0;
    }
    
    public void push(int val) {
        int f=freq_map.getOrDefault(val,0)+1;
        freq_map.put(val,f);
        maxFreq=Math.max(maxFreq,f);

        freq_stack.putIfAbsent(f,new Stack<>());
        freq_stack.get(f).push(val);
    }
    
    public int pop() {
        int num=freq_stack.get(maxFreq).pop();
        freq_map.put(num,freq_map.get(num)-1);
        if(freq_stack.get(maxFreq).isEmpty()){
            maxFreq--;
        }
        return num;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */