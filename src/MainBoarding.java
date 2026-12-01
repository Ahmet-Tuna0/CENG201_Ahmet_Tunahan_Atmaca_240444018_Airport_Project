public class MainBoarding {
    public static void main(String[] args){
        System.out.println(" ===== BOARDING QUEUE =====");
        BoardingQueue boardingQueue = new BoardingQueue();

        boardingQueue.enqueue(new BoardingRequest(100,"THK1234", 1001L));
        boardingQueue.enqueue(new BoardingRequest(101,"THK1234", 1002L));
        boardingQueue.enqueue(new BoardingRequest(102,"THK1234", 1003L));
        boardingQueue.enqueue(new BoardingRequest(103,"THK1234", 1004L));
        boardingQueue.enqueue(new BoardingRequest(104,"THK1234", 1005L));
        boardingQueue.enqueue(new BoardingRequest(105,"THK1234", 1006L));
        boardingQueue.enqueue(new BoardingRequest(106,"THK1234", 1007L));
        boardingQueue.enqueue(new BoardingRequest(107,"THK1234", 1008L));

        System.out.println("\n Inital Boarding Queue(8 Requests Added) : ");
        boardingQueue.printQueue();

        System.out.println("\n 3 Boarding Requests (FIFO) : ");
        for(int i = 1 ; i <= 3; i++){
            BoardingRequest processed = boardingQueue.dequeue();
            if(processed != null){
                System.out.println(" Processed (" + i + " ): " + processed);
            }
        }

        System.out.println("\n Remaining Boarding Queue : ");
        boardingQueue.printQueue();
    }
}
