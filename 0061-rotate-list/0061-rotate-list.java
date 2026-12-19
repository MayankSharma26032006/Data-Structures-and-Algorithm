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
        if(head==null||head.next==null)return head;
        int len = 1;
        ListNode curr = head;
        while(curr!=null&&curr.next!=null){
            curr = curr.next;
            len++;
        }
        curr.next = head;
        curr = head;
        k%=len;
        int n = len-k;
        for(int i = 1;i<n;i++){
            curr = curr.next;
        }
        ListNode newHead = curr.next;
        curr.next = null;
        return newHead;


    }
}