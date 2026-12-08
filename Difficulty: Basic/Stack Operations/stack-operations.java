class MyStack {
    private ArrayList<Integer> list = new ArrayList<>();

    public void push(int x) {
        list.add(x);
    }

    public void pop() {
        if (!list.isEmpty()) {
            list.remove(list.size() - 1);
        }
    }

    public int peek() {
        if (list.isEmpty()) {
            return -1;
        }
        return list.get(list.size() - 1);
    }

    public int getSize() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}