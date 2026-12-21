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
    public void reorderList(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    while(fast!=null&& fast.next!=null && fast.next.next!=null)
    {
        slow = slow.next;
        fast = fast.next.next;
    }

    ListNode curr = slow.next;
    slow.next=null;
    ListNode prev =null;
    while(curr!=null)
    {
       ListNode nxt = curr.next;
       curr.next=prev;
       prev=curr;
       curr=nxt;
    }

    //merge two 
    ListNode l1 = head;
    ListNode l2 = prev;

    while(l1!=null && l2!=null)
    {
        ListNode  nxt = l1.next;
        ListNode nxt2 = l2.next;
        l1.next=l2;
        l2.next=nxt;
        l1=nxt;
        l2=nxt2;
    
    }
    }
}