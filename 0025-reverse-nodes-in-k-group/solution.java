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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head.next == null) return head;
        if (k==1) return head;
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode pre = dummy;
        ListNode curr = head;
        while(curr != null){
            boolean space = checkHasSpace(k, curr);
            if(space){
                pre = reverse(pre, curr, k);
                curr = pre.next;
            } else{
                break;
            }
        }
        return dummy.next;
    }
    public boolean checkHasSpace(int k, ListNode curr){
        for(int i=1;i<=k;i++){
            if(curr == null) return false;
            curr = curr.next;
        }
        return true;
    }
    public ListNode reverse(ListNode pre, ListNode curr, int k){
        for(int i=0; i<k-1;i++){
            ListNode nex = curr.next;
            curr.next = nex.next;
            nex.next = pre.next;
            pre.next = nex;
        }
        return curr;
    }
}
