class BusReservation {
    private boolean seatBooked=false;
    void bookWithoutSync(String customer) {
        if(!seatBooked) {
            System.out.println(customer+" found seat available");
            try{Thread.sleep(100);}
            catch(InterruptedException e){Thread.currentThread().interrupt();return;}
            seatBooked=true;
            System.out.println(customer+" booked the seat");
        } else System.out.println(customer+": seat unavailable");
    }
    synchronized void bookWithSync(String customer) {
        if(!seatBooked){seatBooked=true;System.out.println(customer+" booked the seat");}
        else System.out.println(customer+": seat unavailable");
    }
}
class BusReservationProgram {
    public static void main(String[] args) {
        System.out.println("WITHOUT SYNCHRONIZATION");
        BusReservation b1=new BusReservation();
        Thread t1=new Thread(()->b1.bookWithoutSync("Customer 1"));
        Thread t2=new Thread(()->b1.bookWithoutSync("Customer 2"));
        t1.start();t2.start();
        try{t1.join();t2.join();}
        catch(InterruptedException e){Thread.currentThread().interrupt();}
        System.out.println("\nWITH SYNCHRONIZATION");
        BusReservation b2=new BusReservation();
        Thread t3=new Thread(()->b2.bookWithSync("Customer 1"));
        Thread t4=new Thread(()->b2.bookWithSync("Customer 2"));
        t3.start();t4.start();
    }
}
