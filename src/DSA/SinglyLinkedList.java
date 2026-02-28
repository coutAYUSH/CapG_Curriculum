package DSA;

import LogisticSystem.Pair;

public class SinglyLinkedList {

    private static Node1 head = null;

    public void insertAtHead(int val){
        if(head == null) {
            head = new Node1(val);
            return;
        }

        Node1 temp = new Node1(val);
        temp.next = head;
        head = temp;

    }

    public void insertAtEnd(int val){
        if(head == null){
            head = new Node1(val);
            return;
        }

        Node1 temp = head;
        while(temp.next != null){
            temp = temp.next;
        }

        

    }
}
