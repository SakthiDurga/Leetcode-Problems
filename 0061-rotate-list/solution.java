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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null || k==0) return head;
        ListNode dummy = head;
        int length = 1;
        while(dummy.next != null){
            length++;
            dummy = dummy.next;
        }
        k = k%length;
        if(k%length == 0) return head;
        int pos = length - k - 1;
        dummy.next = head;
        ListNode curr = head;
        while (pos > 0){
            curr = curr.next;
            pos--;
        }
        head = curr.next;
        curr.next = null;
        return head;
    }
}
