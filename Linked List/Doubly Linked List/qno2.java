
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

        // Creating initial nodes
        Node first = new Node(20);
        Node second = new Node(30);

        first.next = second;
        second.prev = first;

        Node head = first;

        // Inserting at the beginning
        Node newNode = new Node(10);

        newNode.next = head;
        head.prev = newNode;
        head = newNode;

        // Inserting at the end
        Node last = new Node(40);

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = last;
        last.prev = temp;

        // Printing the linked list
        temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
