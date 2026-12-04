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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next == null){
            return head = null;
        }
        ListNode current = reverseList(head);
        if (n == 1) return reverseList(current.next);
        ListNode temp = current;
        for(int i = 0;i<n-2;i++){
            temp = temp.next; 
        }
        temp.next = temp.next.next;
        current = reverseList(current);
        return current;
    }
    
    public ListNode reverseList(ListNode head) {
        if(head == null){
            return head;
        }
        ListNode node = new ListNode();
        ListNode current = head;
        ListNode next = null;
        while(current!=null){
            next = current.next;
            current.next = node.next;
            node.next = current;
            current = next;
        }
        return node.next;
    }
}