public class circularlinkedlist {


    private Node head;
    private Node tail;

    public circularlinkedlist(){
        this.head=null;
        this.tail=null;
    }

    public void insert(int val){
        Node node = new Node (val);
        if(head == null){
            head = node;
            tail = node;
            return;
        }
         tail.next=node;
        node.next=head;
        tail = node;
    }

    public void display(){
        Node node = head;
        if(head == tail ){
            System.out.print (node.val);
        }
        do{
            System.out.println (node.val+" -> ");
            node=node.next;
        }while(node==tail);
    }

    private class Node{
        int val;
        Node next;

        public Node(int val){
            this.val=val;
        }
    }

    public static void main(String[] args) {
        circularlinkedlist cll = new circularlinkedlist ();
        cll.insert ( 10 );
        cll.insert ( 20 );
        cll.insert ( 30 );
        cll.insert ( 40 );
        cll.insert ( 50 );
        cll.display ();

    }
}
