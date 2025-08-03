public class LinkedList {
    class Node{
        int data;
        Node next;
    
    public Node (int data){
        this.data=data;
        this.next=null;
    }
}
    public static Node head;
    public static Node tail;
    public static Node size;
  public void addFirst(int data){
    Node newNode = new Node(data);
    if(head==null){
head=tail=newNode;
    }
    
    newNode.next = head;
    head = newNode;
  }
  public void addLast(int data){
   Node newNode = new Node(data);
   size++;
    if(tail==null){
        head=tail=newNode;
    }
    tail.next = newNode;
   tail=newNode;
  }
    public void print(){
        
        Node temp  = head;
        while (temp!=null) {
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void addMiddle(int index,int data){
if(index==0){

    addFirst(data);
    return;
}
Node newNode = new Node(data);
size++;

int i=0;
Node temp =head;
while(i<index-1){
    temp=temp.next;
    i++;
}
newNode.next = temp.next;
temp.next =newNode;

    }
    public int helper(Node head,int key){
        if(head==null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }
        return idx+1;
    }
    public int research(int key){
return helper(head,key);
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst((1));
        ll.addLast(2);
        ll.print();
        ll.addMiddle(2, 9);
        ll.print(ll.size);
    }
}
