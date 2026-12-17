public class MainAirportSystem {
    public static void main(String[] args) {
        AirportSystem airport = new AirportSystem();

        // Step 1: Add 10 passengers
        airport.addPassenger(new Passenger(100, "Tunahan",  "THK1234", "Business", 1));
        airport.addPassenger(new Passenger(101, "Ali Berk", "THK1234", "Economy",  3));
        airport.addPassenger(new Passenger(102, "Eren",     "THK1234", "First",    1));
        airport.addPassenger(new Passenger(103, "Mert",     "THK1234", "Economy",  2));
        airport.addPassenger(new Passenger(104, "Elif",     "THK1234", "Business", 2));
        airport.addPassenger(new Passenger(105, "Eylül",    "THK1234", "First",    1));
        airport.addPassenger(new Passenger(106, "Zeynep",   "THK1234", "Economy",  3));
        airport.addPassenger(new Passenger(107, "Emre",     "THK1234", "Business", 1));
        airport.addPassenger(new Passenger(108, "Kaan",     "THK1234", "Economy",  2));
        airport.addPassenger(new Passenger(109, "Selin",    "THK1234", "First",    1));

        // Step 2: Add 5 boarding requests to the queue
        airport.addBoardingRequest(new BoardingRequest(100, "THK1234", 1001L));
        airport.addBoardingRequest(new BoardingRequest(101, "THK1234", 1002L));
        airport.addBoardingRequest(new BoardingRequest(102, "THK1234", 1003L));
        airport.addBoardingRequest(new BoardingRequest(104, "THK1234", 1005L));
        airport.addBoardingRequest(new BoardingRequest(105, "THK1234", 1006L));

        // Step 3: Add 2 boarding records to the stack
        airport.addBoardingRecord(new BoardingRecord(108, "THK1234", 1009L));
        airport.addBoardingRecord(new BoardingRecord(109, "THK1234", 1010L));

        // Step 4: Process 4 boarding requests
        System.out.println("=== PROCESSING 4 BOARDING REQUESTS ===");
        airport.processBoardingRequest();
        airport.processBoardingRequest();
        airport.processBoardingRequest();
        airport.processBoardingRequest();

        // Step 5: Print the final system state
        airport.printSystemState();

        // Step 6: Sort and print passengers by ticketClass
        airport.sortAndPrintPassengersByTicketClass();
    }
}
