public class MyStack {
    Node head;
    Node middle;
    int size;

    public MyStack(){
        head = null;
        middle = null;
        size = 0;
    }

    public void push(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        if(head != null) {
            head.prev = newNode;
        }
        head = newNode;
        size++;
        if (size==1){
            middle = newNode;
        }
        else if (size % 2 != 0){
            middle = middle.prev;
        }
    }

    public int pop(){
        if (size==0) return -1;
        int value = head.data;
        head = head.next;
        if(head != null) head.prev = null;
        size--;
        if (size % 2 == 0 && middle != null){
            middle = middle.next;
        }
        return value;
    }

    public int deleteMiddle(){
        if(size == 0) return -1;
        int value = middle.data;

        if (size == 1) {
            head = middle = null;
        }else if (middle == head){
            head = head.next;
            head.prev = null;
            middle = head;
        }
        else {
            middle.prev.next = middle.next;
            if(middle.next != null){
                middle.next.prev = middle.prev;
            }


            if (size % 2 == 0) {
                middle = middle.next;
            } else {
                middle = middle.prev;
            }
        }
        size--;
        return value;
    }

    public void printList(){
        Node current = head;
        System.out.println("Stack size: " + size);

        if (current == null){
            System.out.println("Stack is empty.");
            return;
        }

        while(current != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
