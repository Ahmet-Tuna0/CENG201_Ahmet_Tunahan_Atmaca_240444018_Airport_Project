// Queue implementation using linked list (FIFO)
public class BoardingQueue {
    private Node front;
    private Node rear;
    private int count;

    //Constructor intialize empty queue
    public BoardingQueue(){
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Add a new boarding request to the end/rear of the queue
    public void enqueue(BoardingRequest request){
        Node newNode = new Node(request);

        // if the queue is empty front and rear beecome to new node
        if(front == null){
            front = newNode;
            rear = newNode;
        }
        else{
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    // Remove and return first request from the front of the queue.
    public BoardingRequest dequeue(){
        if(front == null){
            System.out.println("Queue is empty! Nothing to do dequeue. ");
            return null;
        }

        BoardingRequest removedRequest = front.requestData;
        front = front.next;

        // if the queue is become empty after remove the last element
        if(front == null){
            rear = null;
        }

        count--;
        return removedRequest;
    }

    public int size(){
        return count;
    }

    public void printQueue(){
        if(front == null){
            System.out.println("Boarding queue is empty now. ");
            return;
        }

        System.out.println(" === Boarding Queue (Size: " + count + ") === ");
        Node current = front;
        while(current != null){
            System.out.println(current.requestData);
            current = current.next;
        }
    }
}
