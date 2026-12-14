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
    public int[] nextLargerNodes(ListNode head) {
        ListNode temp=head;
        int c=0;
        while(temp!=null){
           c++;
           temp=temp.next;
        }
        int ans[]=new int[c];
        ListNode start=head;
        temp=head;
        int j=0;
        while(start!=null){
            temp=start.next;
            while(temp!=null){
                if(temp.val>start.val){
                    ans[j]=temp.val;
                    break;
                }
                temp=temp.next;
            }
            j++;
            start=start.next;
        }
        return ans;
    }
}