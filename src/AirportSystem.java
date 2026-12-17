public class AirportSystem {
    private final PassengerList passengerList;
    private final BoardingQueue boardingQueue;
    private final BoardingStack boardingStack;

    // Initializes all three data used in the system
    public AirportSystem() {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
    }

    // Adds a passenger to the passenger list
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
    }

    // Adds a boarding request to the FIFO queue
    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    // Adds a completed boarding record to the LIFO stack
    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    // Processes the next boarding request from the queue
    public void processBoardingRequest() {
        BoardingRequest processed = boardingQueue.dequeue();
        if (processed != null) {
            System.out.println("Processed Boarding Request: " + processed);
        } else {
            System.out.println("No boarding requests left to process.");
        }
    }

    // Prints the current state of the passenger list
    public void printPassengers() {
        System.out.println("\n=== REGISTERED PASSENGERS ===");
        passengerList.printList();
    }

    // Prints the current state of the boarding queue
    public void printQueue() {
        System.out.println("\n=== BOARDING REQUESTS ===");
        boardingQueue.printQueue();
    }

    // Prints the current state of the boarding stack
    public void printStack() {
        System.out.println("\n=== BOARDING RECORDS ===");
        boardingStack.printStack();
    }

    // Prints all components of the system together
    public void printSystemState() {
        printPassengers();
        printQueue();
        printStack();
    }

    // Assigns a numeric priority to each ticket class for sorting
    private int getTicketPriority(String ticketClass) {
        if (ticketClass == null) {
            return 4;
        }
        String cleanClass = ticketClass.trim().toLowerCase();
        if (cleanClass.contains("first")) {
            return 1; // Highest priority
        } else if (cleanClass.contains("business")) {
            return 2;
        } else if (cleanClass.contains("economy")) {
            return 3; // Lowest priority
        }
        return 4;
    }

    // Sorts passengers by ticketClass using Bubble Sort and prints them
    public void sortAndPrintPassengersByTicketClass() {
        // Count how many passengers are in the linked list
        int count = 0;
        Node current = passengerList.getHead();
        while (current != null) {
            count++;
            current = current.next;
        }

        if (count == 0) {
            System.out.println("No passengers to sort.");
            return;
        }

        // Copy passenger references into a temporary array for easy sorting
        Passenger[] tempArray = new Passenger[count];
        current = passengerList.getHead();
        for (int i = 0; i < count; i++) {
            tempArray[i] = current.data;
            current = current.next;
        }

        // Bubble Sort based on ticket class priority First -> Business -> Economy
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                int p1 = getTicketPriority(tempArray[j].getTicketClass());
                int p2 = getTicketPriority(tempArray[j + 1].getTicketClass());

                if (p1 > p2) {
                    Passenger temp = tempArray[j];
                    tempArray[j] = tempArray[j + 1];
                    tempArray[j + 1] = temp;
                }
            }
        }

        // Print the sorted passengers
        System.out.println("\n=== PASSENGERS SORTED BY TICKET CLASS ===");
        for (int i = 0; i < count; i++) {
            System.out.println(tempArray[i]);
        }
    }
}

