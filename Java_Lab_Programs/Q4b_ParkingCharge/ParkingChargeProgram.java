import java.util.Scanner;
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}
class VehicleParking implements ParkingCharge {
    String vehicleNumber,vehicleType; int parkingHours;
    VehicleParking(String n,String t,int h){vehicleNumber=n;vehicleType=t;parkingHours=h;}
    public double calculateCharge(){return 0;}
    public void displayParkingDetails(){
        System.out.println("Vehicle Number: "+vehicleNumber);
        System.out.println("Vehicle Type: "+vehicleType);
        System.out.println("Parking Hours: "+parkingHours);
        System.out.println("Total Charge: Rs. "+calculateCharge());
    }
}
class TwoWheeler extends VehicleParking {
    TwoWheeler(String n,int h){super(n,"Two Wheeler",h);}
    public double calculateCharge(){
        return parkingHours<=2 ? parkingHours*20.0 : 40+(parkingHours-2)*10.0;
    }
}
class FourWheeler extends VehicleParking {
    FourWheeler(String n,int h){super(n,"Four Wheeler",h);}
    public double calculateCharge(){
        return parkingHours<=2 ? parkingHours*50.0 : 100+(parkingHours-2)*30.0;
    }
}
class ParkingChargeProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Vehicle Number: "); String n=sc.nextLine();
        System.out.print("Parking Hours: "); int h=sc.nextInt();
        if(h<=0){System.out.println("Invalid hours");sc.close();return;}
        System.out.println("1. Two Wheeler  2. Four Wheeler");
        int choice=sc.nextInt(); ParkingCharge p;
        if(choice==1)p=new TwoWheeler(n,h);
        else if(choice==2)p=new FourWheeler(n,h);
        else{System.out.println("Invalid choice");sc.close();return;}
        p.displayParkingDetails(); sc.close();
    }
}
