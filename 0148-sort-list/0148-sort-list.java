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
    public ListNode sortList(ListNode head) {
        if(head==null||head.next==null)return head;
        ListNode middle = middle(head);
        ListNode sMiddle = middle.next;
        middle.next = null;
        ListNode head1 = sortList(head);
        ListNode head2 = sortList(sMiddle);
        ListNode ans = merge(head1,head2);
        return ans;
    }
    public ListNode merge(ListNode a,ListNode b){
        if(a==null)return b;
        if(b==null)return a;
        while(a!=null||b!=null){
            if(a.val>b.val){
                b.next = merge(a,b.next);
                return b;
            }
            else{
                a.next = merge(a.next,b);
                return a;
            }
        }
        return null;
    }
    public ListNode middle(ListNode head){
        if(head==null||head.next==null)return head;
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null&&fast.next!=null&&fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}