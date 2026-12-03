public class BoardingStack {
    private Node top;
    private int size;

    // Creates and empty stack
    public BoardingStack(){
        this.top = null;
        this.size = 0;
    }

    // Check if the stack has no element
    public boolean isEmpty(){
        return top == null;
    }

    // Adds a new boarding record to top of the stack
    public void push(BoardingRecord record){
        if(record == null){
            return;
        }

        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // Removes and returns from the boarding record to top of the stack
    public BoardingRecord pop(){
        if(isEmpty()){
            System.out.println("Stack is empty. Nothing to pop !");
            return null;
        }
        BoardingRecord popData = top.recordData;
        top = top.next;
        size--;
        return popData;
    }

    // Returns the top record without removing it
    public BoardingRecord peek(){
        if(isEmpty()){
            System.out.println("Stack is empty. Nothing to peek !");
            return null;
        }
        return top.recordData;
    }

    // Returns the current number of records in the stack
    public int size(){
        return size;
    }

    //Prints all records in stack from top to bottom
    public void printStack(){
        if(isEmpty()){
            System.out.println("Stack is empty now.");
            return;
        }
        System.out.println(" ===== Boarding Stack (Top to Bottom) ===== ");
        Node current = top;
        while(current != null){
            System.out.println(current.recordData);
            current = current.next;
        }
    }
}
