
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

        // Printing in forward direction
        System.out.println("Forward Direction:");

        Node temp = first;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        // Printing in backward direction
        System.out.println("\nBackward Direction:");

        temp = third;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
}
