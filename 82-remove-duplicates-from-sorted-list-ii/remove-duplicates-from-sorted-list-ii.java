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
    public ListNode deleteDuplicates(ListNode head) {
       HashMap<Integer, Integer> mp=new HashMap<>();
       ListNode temp=head;
       while(temp!=null){
        mp.put(temp.val,mp.getOrDefault(temp.val,0)+1);
        temp=temp.next;
       }
       ArrayList<Integer> ans=new ArrayList<>();
       for(Map.Entry<Integer,Integer>entry:mp.entrySet()){
        if(entry.getValue()==1){
            ans.add(entry.getKey());
        }
       }
       Collections.sort(ans);
       ListNode dummy=new ListNode(-1);
       ListNode curr=dummy;
       for(int num:ans){
        curr.next=new ListNode(num);
        curr=curr.next;
       }
       return dummy.next;
    }
}