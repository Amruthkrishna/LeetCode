/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public ListNode KthNode(ListNode temp, int k) {
        
        k -= 1;
        while (temp != null && k>0) {
            k--;
            temp = temp.next;
        }
        return temp;
    }

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int n = 0;

        ListNode temp = head;

        while (temp != null) {
            n++;
            temp = temp.next;
        }

        k = k % n;

        if (k == 0) {
            return head;
        }

        head = reverse(head);

        ListNode kNode = KthNode(head, k);

        ListNode second = kNode.next;

        kNode.next = null;

        ListNode first = reverse(head);
        second = reverse(second);

        ListNode tail = first;

        while (tail.next != null) {
            tail = tail.next;
        }

        tail.next = second;

        return first;
    }
}