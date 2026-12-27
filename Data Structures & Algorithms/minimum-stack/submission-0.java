class MinStack {

    private ArrayDeque<int[]> minStack;

    public MinStack() {
        this.minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(this.minStack.isEmpty()){
            this.minStack.push(new int[]{val, val});
        }else{
            this.minStack.push(new int[]{val, Math.min(val, this.getMin())});
        }
    }
    
    public void pop() {
        this.minStack.pop();
    }
    
    public int top() {
        return this.minStack.peek()[0];
    }
    
    public int getMin() {
        return this.minStack.peek()[1];
    }
}
