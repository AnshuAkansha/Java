package linkedlist;

public class reorderList {
    public void reorderLinkedList(Node head) {
        //missing base case
        if(head==null || head.next==null || head.next.next==null)
        {
            return;
        }
        Node current = head;
        while(current==null || current.next==null || current.next.next==null)
        {
            Node temp = current.next;
            Node secondLast = findSecondLast(current);
            Node tail = secondLast.next;
            current.next = tail;
            tail.next = temp;
            secondLast.next = null;
            current = temp;
        }

    }
    public Node findSecondLast(Node head)
    {
        while(head.next.next!=null)
        {
            head=head.next;
        }
        return head;
    }
    public static void main(String[] args)
    {
        Node head = new Node(1);
        Node node1 = new Node(2);
        Node node2 = new Node(3);
        Node node3 = new Node(4);

        head.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = null;
        reorderList list = new reorderList();
        list.reorderLinkedList(head);

        Node curr = head;
        while(head.next!=null)
        {
            System.out.print(curr + "->" + curr.next);
            curr = curr.next;
        }
    }
}
