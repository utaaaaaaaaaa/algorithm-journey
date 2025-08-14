package class009;

public class ListReverse {

    public static class ListNode {

        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    //反转链表
    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode temp = curr;
            curr = curr.next;
            temp.next = prev;
            prev = temp;
        }
        return prev;
    }

    //双节点链表
    public static class DoubleListNode{

        int val;
        DoubleListNode last;
        DoubleListNode next;

        public DoubleListNode(int val) {
            this.val = val;
        }

        public DoubleListNode(int val, DoubleListNode last, DoubleListNode next) {
            this.val = val;
            this.last = last;
            this.next = next;
        }

    }

    public static DoubleListNode reverseDoubleList(DoubleListNode head) {
        DoubleListNode prev = null;
        DoubleListNode curr = head;
        while (curr != null) {
            DoubleListNode temp = curr;
            curr = curr.next;
            temp.next = prev;
            temp.last = curr;
            prev = temp;
        }
        return prev;
    }

}
