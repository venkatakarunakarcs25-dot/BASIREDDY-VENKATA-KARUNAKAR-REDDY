import java.util.Scanner;
import java.util.InputMismatchException;
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message){super(message);}
}
class Reservation {
    boolean[] seats=new boolean[10];
    void reserveSeat(int seat) throws SeatAlreadyBookedException {
        if(seat<1 || seat>10)throw new IllegalArgumentException("Invalid seat number (1-10)");
        if(seats[seat-1])throw new SeatAlreadyBookedException("Seat already booked");
        seats[seat-1]=true;
        System.out.println("Seat "+seat+" booked successfully");
    }
}
class RailwayReservationProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); Reservation r=new Reservation();
        try {
            for(int i=1;i<=2;i++){
                System.out.print("Attempt "+i+" - Enter seat number: ");
                r.reserveSeat(sc.nextInt());
            }
        } catch(SeatAlreadyBookedException e){System.out.println(e.getMessage());}
          catch(IllegalArgumentException e){System.out.println(e.getMessage());}
          catch(InputMismatchException e){System.out.println("Incorrect input; enter a number");}
        finally{System.out.println("Transaction completed");sc.close();}
    }
}
