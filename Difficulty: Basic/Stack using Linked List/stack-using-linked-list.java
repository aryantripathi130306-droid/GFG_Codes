class myStack {

    // We use 'top' to point to the most recently added node (top of stack)
    Node top = null;
    int count = 0;  // to track size efficiently

    // Constructor - already given, but we can initialize if needed
    public myStack() {
        // top = null;   // already null by default
        // count = 0;
    }

    // (i) push(x): Insert at top
    public void push(int x) {
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // (ii) pop(): Remove from top
    public void pop() {
        if (top == null) {
            return;  // or you can throw exception - but problem allows silent fail
        }
        top = top.next;
        count--;
    }

    // (iii) peek(): Return top element or -1 if empty
    public int peek() {
        if (top == null) {
            return -1;
        }
        return top.data;
    }

    // (iv) isEmpty(): Check if stack is empty
    public boolean isEmpty() {
        return top == null;
        // or return count == 0;
    }

    // (v) size(): Return current number of elements
    public int size() {
        return count;
        // or traverse and count (but O(n) - worse)
    }
}