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
    public ListNode partition(ListNode head, int x) {
        ListNode temp=head;
        ListNode dummy1=new ListNode(0);
        ListNode dummy2=new ListNode(0);
        ListNode p1=dummy1;
        ListNode p2=dummy2;
        while(temp!=null)
        {
            if(temp.val<x)
            {
                p1.next=temp;
                p1=p1.next;
            } 
            else{
                p2.next=temp;
                p2=p2.next;
            }
            temp=temp.next;
        }
        p2.next=null;
        p1.next=dummy2.next;
        return dummy1.next;
    }
}
