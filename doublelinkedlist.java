public class doublelinkedlist {

    private Node head;

    public void insertFirst(int val) {
        Node node = new Node ( val );
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        }
        head = node;
    }

    public void insertLast(int val) {
        Node node = new Node ( val );
        node.next = null;
        if (head == null) {
            node.prev = null;
            head = null;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        node.prev = temp;
        temp.next = node;

    }

    public void insert(int val, int index) {
        Node node = new Node ( val );
        if (index == 0) {
            insertFirst ( val );
        }
        Node temp = head;
        for (int i = 1 ; i < index ; i++) {
            temp = temp.next;
        }
        Node temp2 = temp.next;
        temp.next = node;
        node.prev = temp;
        node.next = temp2;
        temp2.prev = node;
    }

    public void display() {
        Node node = head;
        while (node != null) {
            System.out.print ( node.val + " -> " );
            node = node.next;
        }
        System.out.print ( "end" );
    }

    public void displayrev() {
        Node node = head;
        while (node.next != null) {
            node = node.next;
        }
        while (node != null) {
            System.out.print ( node.val + " <- " );
            node = node.prev;
        }
    }

    public void deleteFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
        head.prev = null;
    }

    public void deleteLast() {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        Node temp1 = temp.prev;
        temp1.next = null;
    }

    public void delete(int index) {
        Node temp = head;
        for (int i = 0 ; i < index ; i++) {
            temp = temp.next;
        }
        Node temp1 = temp.prev;
        Node temp2 = temp.next;
        temp1.next = temp2;
        temp2.prev = temp1;
    }


    private class Node{
        int val;
        Node next;
        Node prev;

        public Node(int val){
            this.val=val;
        }

        public Node(int val, Node next , Node prev){
            this.val=val;
            this.next=next;
            this.prev=prev;
        }
    }

    public static void main (String args []){
        doublelinkedlist prac = new doublelinkedlist ();
        prac.insertFirst ( 10 );
        prac.insertFirst ( 20);
        prac.insertFirst ( 30 );
        prac.insertFirst ( 40 );

        prac.insertLast ( 50 );
        prac.insert ( 60,2 );
        prac.deleteFirst ();
        prac.deleteLast ();
        prac.delete ( 2 );
        prac.display ();


    }

}
