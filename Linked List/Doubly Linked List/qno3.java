
class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating nodes
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        // Connecting nodes
        first.next = second;
        second.prev = first;

        second.next = third;
        third.prev = second;

        Node head = first;

        // Position after which we insert
        int position = 2;

        // New node
        Node newNode = new Node(25);

        Node temp = head;

        // Reaching the given position
        for (int i = 1; i < position; i++) {
            temp = temp.next;
        }

        // Connecting the new node
        newNode.next = temp.next;
        newNode.prev = temp;

        temp.next.prev = newNode;
        temp.next = newNode;

        // Printing the linked list
        temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
