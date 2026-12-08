class Solution {
    public Node insertInMiddle(Node head, int x) {
        Node newNode = new Node(x);

        // Edge case: empty list
        if (head == null) {
            return newNode;
        }

        Node slow = head;
        Node fast = head.next;

        // Move slow by 1 step and fast by 2 steps
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Insert newNode right after slow
        newNode.next = slow.next;
        slow.next = newNode;

        return head;
    }
}