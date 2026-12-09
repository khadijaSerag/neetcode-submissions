class MyStack {

    ArrayList<Integer> list;

    public MyStack() {
       list = new ArrayList<>();
    }
    
    public void push(int x) {
        list.add(x);
    }
    
    public int pop() {
        int x = list.size()-1;
        return list.remove(x);
    }
    
    public int top() {
       return list.get(list.size()-1);
    }
    
    public boolean empty() {
        return list.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */