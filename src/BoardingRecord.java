public class BoardingRecord {
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    //Intialize a boarding record with parameters
    public BoardingRecord(int passengerId, String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // Getter Methods
    public int getPassengerId(){
        return passengerId;
    }

    public String getFlightNumber(){
        return flightNumber;
    }

    public long getRequestTime(){
        return requestTime;
    }

    // Formats to Boarding Record details for output
    @Override
    public String toString(){
        return "Boarding Record: Passenger ID = " + passengerId +
                ", Flight = " + flightNumber +
                ", Timestamp = " + requestTime;
    }
}
