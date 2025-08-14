package class011;

public class AddTwoNumbers {

    public static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int m = (l1.val + l2.val) % 10;
        int n = (l1.val + l2.val) / 10;
        ListNode head = new ListNode(m, null);
        ListNode cur = head;
        while (l1.next != null && l2.next != null) {
            l1 = l1.next;
            l2 = l2.next;
            m = (l1.val + l2.val + n) % 10;
            n = (l1.val + l2.val + n) / 10;
            cur.next = new ListNode(m, null);
            cur = cur.next;
        }
        while (l1.next != null) {
            l1 = l1.next;
            m = (l1.val + n) % 10;
            n = (l1.val + n) / 10;
            cur.next = new ListNode(m, null);
            cur = cur.next;
        }
        while (l2.next != null) {
            l2 = l2.next;
            m = (l2.val + n) % 10;
            n = (l2.val + n) / 10;
            cur.next = new ListNode(m, null);
            cur = cur.next;
        }
        if (n != 0)cur.next = new ListNode(n, null);
        return head;
    }

}
