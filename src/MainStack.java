public class MainStack {
    public static void main(String[] args) {
        BoardingStack stack = new BoardingStack();

        // Add 5 boarding record to the stack
        stack.push(new BoardingRecord(100, "THK1234", 1001L));
        stack.push(new BoardingRecord(101, "THK1234", 1002L));
        stack.push(new BoardingRecord(102, "THK1234", 1003L));
        stack.push(new BoardingRecord(104, "THK1234", 1004L));
        stack.push(new BoardingRecord(105, "THK1234", 1005L));

        System.out.println(" Initial stack after adding 5 records. ");
        stack.printStack();

        // View the recent record without popping it
        System.out.println("\n Most recent record (peek) = " + stack.peek());

        // Pop 2 records from the top of the stack
        System.out.println("\n Popping 2 records: ");
        System.out.println("Popped - 1: " + stack.pop());
        System.out.println("Popped - 2: " + stack.pop());

        // Print the remaining records in stack
        System.out.println("\n Remaining stack after popping 2 records : ");
        stack.printStack();
    }
}
