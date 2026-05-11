// Approach : Linked List

class Solution{

    public ListNode addTwoNumbers(ListNode first, ListNode second){

        ListNode dummy = new ListNode(0);

        ListNode current = dummy;

        int carry = 0;

        while(first != null || second != null || carry != 0){

            int sum = carry;

            if(first != null){
                sum += first.val;
                first = first.next;
            }

            if(second != null){
                sum += second.val;
                second = second.next;
            }

            carry = sum / 10;

            current.next = new ListNode(sum % 10);

            current = current.next;
        }

        return dummy.next;
    }
}

/*
Time Complexity : O(max(n,m))
Space Complexity : O(max(n,m))
*/