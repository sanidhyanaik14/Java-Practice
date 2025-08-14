public class linkedlist {
    
    public class Node{

        String data; //class memeber variable
        Node next;

        Node(String data){   // constructor of class node
            this.data = data; //initialization for current node parameter of data
            this.next = null;
            size++ ;
        }
 }
// defining function for addFirst at starting of linkedlist
public void addFirst(String data){
    Node newNode = new Node(data); // creating object of class Node with object reference variable new node
    newNode.next = head;
    head =newNode; 

}

public void addLast(String data){
    Node newNode = new Node(data);
    if(head==null){ //checking if linkedlist is empty
        head= newNode;
        return;
    }

    Node lastNode =head;
    while(lastNode.next !=null){
        lastNode =lastNode.next;
    }
    lastNode.next = newNode;

}
public void printList(){
    Node currNode =head;

    while(currNode != null){
        System.out.print(currNode.data+"->");
        currNode = currNode.next;
    }
    system.out.println("null");

}
public void removeFirst(){
    if (head ==null){
        System.out.println("Empty List, nothing to delete")
        return;
    }
    head =this.head.next;
    size--;
}
public void removeLast(){
    if(head==null){
        System.out.println("Empty List, nothing to delete");
        return;
    }
    size--;
    if(head.next==null){
        head =null;
        return;
    }
    Node currNode = head;
    Node lastNode =head.next;
}

}
