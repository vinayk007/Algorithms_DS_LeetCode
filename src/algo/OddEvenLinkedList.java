package algo;

import java.util.LinkedList;
import java.util.List;

public class OddEvenLinkedList {
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        System.out.println("Original List:");
        printList(head);
//        oddEvenLinkedList(head);
        reverseLinkedList(head);
    }
    public static void reverseLinkedList(Node head) {
        System.out.println("reverseLinkedList head -> " +head.val);
        Node prev = null;
        while(head != null){
            System.out.println("start -> " +head.val);
            Node temp = head.next;
            head.next = prev;
            prev = head;
            head = temp;
        }
        System.out.println("end -> " +prev.val);
        printList(prev);
    }

    public static void oddEvenLinkedList(Node head) {
        System.out.println("oddEvenLinkedList head -> " +head.val);
        Node even = head.next;
        int i=1;
        Node temp = head;
        Node temp2 = even;
        while(temp2 != null && temp2.next != null){
            if(i % 2 == 1){
                System.out.println("O i =" +i +" -> " +temp.val);
                temp.next = temp.next.next;
                temp = temp.next;
            }else {
                System.out.println("E i =" +i +" -> " +temp2.val);
                temp2.next = temp2.next.next;
                temp2 = temp2.next;
            }
            i++;
        }
        temp.next = even;

        System.out.println("Final List:");
        printList(head);
    }

    // Helper function to print list
    public static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }   
}
 class Node {
    int val;
    Node next;
    Node() {}
    Node(int val) { this.val = val; }
    Node(int val, Node next) { this.val = val; this.next = next; }
}
