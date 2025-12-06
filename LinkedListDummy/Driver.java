package LinkedListDummy;

public class Driver {
    public static void main(String[] args) {
        Node head = new Node(10);
        Node nodeA = new Node(20);
        Node nodeB = new Node(30);
        Node nodeC = new Node(40);
        Node nodeD = new Node(50);
        Node nodeE = new Node(60);
        System.out.println(head);
        System.out.println(head.value);
        System.out.println(head.next);
        head.next=nodeA;
        System.out.println(nodeA);
        System.out.println(head.next);
        head.next.next=nodeB;
        head.next.next.next=nodeC;
        head.next.next.next.next=nodeD;
        head.next.next.next.next.next=nodeE;
        // head.next.next.next.next.next.next=head; //Circular linked list
        int size = getSize(head);
        System.out.println("Total size is "+ size);
        printNodes(head);
        addNode(head,70);
        printNodes(head);

    }

    public static int getSize(Node x){
        int count =0;
        while (x!=null) {
            count++;
            x=x.next;
        }
        return count;
    }

    public static void printNodes(Node x){
        if(x==null){
            System.out.println("null");
            return;
        }
        while (x!=null) {
            System.out.print(x.value+"->");
            x=x.next;
        }
        System.out.println("null");
    }
    public static void addNode(Node x , int value){
        Node newNode = new Node(value);
        if(x==null){
            x=newNode;
            return;
        }
        while (x.next != null) {
            x=x.next;
        }
        x.next=newNode;
    }

}
