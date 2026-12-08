class Solution {
    Node deleteMid(Node head) {

        // Case 1: Only one node
        if (head == null || head.next == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;
        Node prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Delete middle
        prev.next = slow.next;

        return head;
    }
}