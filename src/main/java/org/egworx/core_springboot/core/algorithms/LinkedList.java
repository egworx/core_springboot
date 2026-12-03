package org.egworx.core_springboot.core.algorithms;

import java.util.HashSet;
import java.util.Set;

public class LinkedList {
    static class Node {
        String data;
        Node next;
        
        Node() {
            this.data = null;
            this.next = null;
        }
        
        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }
    
    public static void main(String[] args) {
        Node head = new Node("aaa");
        head = insertNode(head, "abc", 1);
        head = insertNode(head, "def", 2);
        head = insertNode(head, "hij", 3);
        head = insertNode(head, "klm", 4);
        head = insertNode(head, "nop", 5);
        head = insertNode(head, "qrs", 6);
        head = insertNode(head, "tuv", 6);
        head = insertNode(head, "rti", 7);
        
        //head = insertNode(head, "bbb", 3);
        
        //head = appendNode(head, "vvv");
        //head = appendNode(head, "klm");
        
        //head = prependNode(head, "ddd");
        //head = prependNode(head, "ggg");
        
        //printLinkedList(head);
        
        //head = deleteNode(head, null, 3);
        
        //head = reverse(head);
        
        printLinkedList(head);
        
        Node head2 = new Node("111");
        head2 = insertNode(head2, "222", 1);
        head2 = insertNode(head2, "333", 2);
        head2 = insertNode(head2, "444", 3);
        head2 = insertNode(head2, "555", 4);
        
        //Node node_mrg_val = findMergePointByValue(head, head2);
        //System.out.println(node_mrg_val.data);
        
        //Node cycle = detectCycle(head);
        //System.out.println("CYCLE: " + ((cycle == null) ? "FALSE" : "TRUE (" + cycle.data + ")"));
    }
    
    public static Node insertNode(Node head, String data, int position) {
        Node node_new = new Node(data);
        Node node_tmp = new Node();
        node_tmp.next = head;

        Node node_itr = node_tmp;
        for (int i = 0; i < position; i++) {
            node_itr = node_itr.next;
        }

        node_new.next = node_itr.next;
        node_itr.next = node_new;
        
        return node_tmp.next;
    }
    
    public static Node insertNode2(Node head, String data, int position) {
        int counter = 0;
        Node node = head;
        Node node_new = new Node(data);
        Node node_prev = null;

        while (counter < position) {
            node_prev = node;
            node = node.next;

            counter++;
        }

        node_new.next = node;

        if (counter == 0) {
            head = node_new;
        } else {
            node_prev.next = node_new;
        }

        return head;
    }
    
    public static Node prependNode(Node head, String data) {
        Node node_new = new Node(data);
        Node node_tmp = new Node();
        node_tmp.next = head;
        
        node_new.next = node_tmp.next;
        node_tmp.next = node_new;
        
        return node_tmp.next;
    }
    
    public static Node appendNode(Node head, String data) {
        Node node_new = new Node(data);
        Node node_tmp = new Node();
        node_tmp.next = head;

        Node node_itr = node_tmp;
        while (node_itr.next != null) {
            node_itr = node_itr.next;
        }

        node_new.next = node_itr.next;
        node_itr.next = node_new;
        
        return node_tmp.next;
    }
    
    public static Node deleteNode(Node head, int position) {
        Node node_tmp = new Node();
        node_tmp.next = head;

        Node node_itr = node_tmp;
        for (int i = 0; i < position - 1; i++) {
            node_itr = node_itr.next;
        }

        node_itr.next = node_itr.next.next;
        
        return node_tmp.next;
    }
    
    public static Node deleteNode2(Node head, int position) {
        if (head == null) {
            return null;
        }

        if (position == 0) {
            return head.next;
        }
        
        int counter = 0;
        Node node = head;
        Node node_prev = null;
        
        while (node.next != null && counter < position) {
            node_prev = node;
            node = node.next;

            counter++;
        }
        
        if (node.next != null) {
            node_prev.next = node.next;
        } else {
            
        }
        
        return head;
    }
    
    public static Node detectCycle(Node head) {
        if (head == null) return null;

        Set<Node> set = new HashSet<>();
        Node node = head;

        while (node != null) {
            if (set.contains(node)) return node;

            set.add(node);
            
            node = node.next;
        }

        return null;
    }
    
    /* !!!! INFINITE LOOP IF COMMON VALUE DOES NOT EXIST !!! */
    public static Node findMergePointByValue(Node headA, Node headB) {
        Node node_itrA = headA;
        Node node_itrB = headB;
        
        while (!node_itrA.data.equals(node_itrB.data)) {
            node_itrA = node_itrA.next == null ? headB : node_itrA.next;
            node_itrB = node_itrB.next == null ? headA : node_itrB.next;
        }
        
        return node_itrA;
    }
    
    public static Node reverse(Node head) {
        Node node_itr = head;
        Node node_prv = null;
        Node node_cur = null;
        
        while (node_itr != null) {
            node_cur = node_itr;
            node_itr = node_itr.next;
            
            //Reverse the link
            node_cur.next = node_prv;
            node_prv = node_cur;
            head = node_cur;
        }
        
        return head;
    }
    
    public static int len(Node head) {
        int counter = 1;
        Node node = head;
        
        while (node.next != null) {
            node = node.next;

            counter++;
        }
        
        return counter;
    }
    
    public static void printLinkedList(Node head) {
        int i = 0;
        
        while (head != null) {
            i++;
            
            System.out.println(i + " = " + head.data);
            
            head = head.next;
        }
    }
}
