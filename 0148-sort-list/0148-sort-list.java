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
    public ListNode merge(ListNode first , ListNode second){
            ListNode  h = new ListNode(0);
            ListNode tail = h;

            while(first != null && second != null){
                if(first.val <= second.val){
                    tail.next =first;
                    first = first.next;
                }
                else{
                    tail.next = second;
                    second = second.next;
                }
                tail = tail.next;
            }

             tail.next = (first != null) ? first : second;

            return h.next;

    }
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null) return head;

            ListNode prev = null , slow = head , fast = head ;

            while(fast != null && fast.next != null){
                prev = slow;
                slow = slow.next;
                fast = fast.next.next;
            }

            prev.next = null;

            ListNode l1 = sortList(head);
            ListNode l2 = sortList(slow);

            return merge(l1 ,l2);
    }
}