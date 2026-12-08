class myStack {
    int currentIndex;
    int arr[];

    public myStack(int n) {
        currentIndex = 0;
        arr = new int[n];
    }

    public boolean isEmpty() {
        return currentIndex == 0;
    }

    public boolean isFull() {
        return currentIndex == arr.length;
    }

    public void push(int x) {
        if (!isFull()) {
            arr[currentIndex++] = x;
        }
    }

    public void pop() {
        if (!isEmpty()) {
            currentIndex--;
        }
    }

    public int peek() {
        return isEmpty() ? -1 : arr[currentIndex - 1];
    }
}