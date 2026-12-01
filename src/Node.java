public class Node{
    public Passenger data;
    public BoardingRequest requestData;
    public Node next;

    public Node(Passenger data){
        this.data = data;
        this.next =null;
    }

    public Node(BoardingRequest data){
        this.requestData = data;
        this.next = null;
    }
}
