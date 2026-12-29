class MinStack {
    private Node values;
    private Node mins;
    private int currentMin;

    public MinStack() {
        values = null;
        mins = null;
        currentMin = Integer.MAX_VALUE;
    }
    
    public void push(int val) {
        values = new Node(val, values);
        if(val <= currentMin){
            currentMin = val;
            mins = new Node(val, mins);
        }
    }
    
    public void pop() {
        if(values.data == currentMin){
            mins = mins.next;
            if(mins == null){
                currentMin = Integer.MAX_VALUE;
            }
            else{
                currentMin = mins.data;
            }
        }
        values = values.next;
    }
    
    public int top() {
        return values.data;
    }
    
    public int getMin() {
        return mins.data;
    }

    private class Node{
        public int data;
        public Node next;
        public Node(int data, Node next){
            this.data = data;
            this.next = next;
        }
    }
}
