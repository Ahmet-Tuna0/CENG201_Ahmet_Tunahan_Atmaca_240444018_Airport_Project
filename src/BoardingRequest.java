// Represents the passenger's boarding requests in queue
public class BoardingRequest {
    private int passengerId;
    private String flightNumber;
    private long requestTime;

    // Constructor for intialize request information
    public BoardingRequest(int passengerId, String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.requestTime = requestTime;
        this.flightNumber = flightNumber;
    }

    // Getter methods
    public int getPassengerId(){
        return passengerId;
    }

    public String getFlightNumber(){
        return flightNumber;
    }

    public long getRequestTime(){
        return requestTime;
    }

    // Request details for the output
    @Override
    public String toString(){
        return "Boarding Request: Passenger ID = " + passengerId +
                ", Flight = " + flightNumber +
                ", Request Time = " + requestTime ;
    }
}
