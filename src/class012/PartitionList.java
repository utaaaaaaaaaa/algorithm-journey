package class012;

public class PartitionList {

    public static class ListNode {
        int val;
        ListNode next;

        public ListNode(int x) {
            val = x;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    //对链表进行分割，使得所有大于等于x的节点都在小于x的节点右侧
    //需要保证各个分区相对位置相同
    public ListNode partition(ListNode head, int x) {
        if (head == null || head.next == null) return head;
        ListNode leftHead = null;
        ListNode rightHead = null;
        ListNode leftTail = null;
        ListNode rightTail = null;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            if (leftHead == null && cur.val < x){
                leftHead = cur;
                leftTail = leftHead;
            }
            else if (rightHead == null && cur.val >= x){
                rightHead = cur;
                rightTail = rightHead;
            }
            else if (leftHead != null && cur.val < x){
                leftTail.next = cur;
                leftTail = leftTail.next;
            }
            else if (rightHead != null && cur.val >= x){
                rightTail.next = cur;
                rightTail = rightTail.next;
            }
        }
        if (rightTail != null) rightTail.next = null;
        if (leftHead == null)return rightHead;
        if (rightHead != null){
            leftTail.next = rightHead;
        }
        return leftHead;
    }

}
