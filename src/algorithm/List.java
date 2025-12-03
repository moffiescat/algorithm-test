package algorithm;


public class List{
    public class ListNode {
        public int val;
        public ListNode next;
        public ListNode(int val){
            this.val=val;
        }
        public ListNode(int val,ListNode next){
            this.val=val;
            this.next=next;
        }
    }

    public class DoubleListNode{
        public int val;
        public DoubleListNode next;
        public DoubleListNode last;
        public DoubleListNode(int val){
            this.val=val;
        }
        public DoubleListNode(int val,DoubleListNode next,DoubleListNode last){
            this.val=val;
            this.next=next;
            this.last=last;
        }
    }

    class solution{
        public static ListNode reverseDoubleList(ListNode head){
            ListNode pre=null;
            ListNode next=null;
            while(head!=null){
                next=head.next;
                head.next=pre;
                pre=head;
                head=next;
            }
            return pre;
        }

        public static DoubleListNode reverseList(DoubleListNode head){
            DoubleListNode pre=null;
            DoubleListNode next=null;
            while(head!=null){
                next=head.next;
                head.next=pre;
                head.last=next;
                pre=head;
                head=next;
            }
            return pre;
        }

        public static ListNode ListMergeTwo(ListNode head1,ListNode head2){//合并单链表
            if (head1 ==null || head2 == null){
                return head1 == null? head2 : head1;
            }

            ListNode head = head1.val<=head2.val? head1 : head2;
            ListNode cur1 = head.next;
            ListNode cur2 = head==head1? head2 : head1;
            ListNode pre = head;
            while(cur1 != null && cur2 != null){
                if(cur1.val<=cur2.val){
                    pre.next = cur1;
                    cur1 = cur1.next;
                }else{
                    pre.next = cur2;
                    cur2 = cur2.next;
                }
                pre = pre.next;
            }
            pre.next = cur1==null? cur2 : cur1;
            return head;
        }


    }
}
