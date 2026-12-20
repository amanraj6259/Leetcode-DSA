/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        Set<ListNode> mp = new HashSet<>();
        ListNode curr = new ListNode();
        curr=head;
        while(curr!=null)
        {
            if(mp.contains(curr))
            {
                return curr;
            }
            mp.add(curr);
            curr = curr.next;
        }
        return null;
    }
}