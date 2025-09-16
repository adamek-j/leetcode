package AddTwoNumbers;

public class Main {
    public static void main(String[] args){
        ListNode l1 = buildList(new int[]{2,4,3});
        ListNode l2 = buildList(new int[]{5,6,4});

    }

    static ListNode buildList(int[] digits){
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for(int i = 0; i < digits.length; i++){
            current.next = new ListNode(0);
            current = current.next;
        }
        return dummy.next;
    }
}
