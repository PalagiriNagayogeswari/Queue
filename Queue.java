//Implementing Queue using LinkedList
// Main Queue class
public class Queue {
    Node head;
    Node tail;

    //Node class to represent a node in linkedlist
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    //insert at tail end-enqueue
    public void append(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
        }else{
            tail.next=newNode;
            tail=newNode;
        }
    }

    //print method to print Queue.
    public void print(){
        Node curr=head;
        while(curr.next!=null){
            System.out.print(curr.data+"-->");
            curr=curr.next;
        }
        System.out.println(curr.data);
    }

    //deletion at begining end-dequeue
    public void dequeue(){
        if(head==null){
            System.out.println("List is empty");
        }
        else{
            head=head.next;
        }

    }

    //Main method to implement Queue.
    public static void main(String[] args){
        Queue queue=new Queue();
        //appending to queue
        queue.append(56);
        queue.append(30);
        queue.append(70);

        queue.print();

        System.out.println();

        //deleting the element at the begining.
        queue.dequeue();
        queue.print();

        System.out.println();

        queue.append(80);
        queue.print();
    }

}

