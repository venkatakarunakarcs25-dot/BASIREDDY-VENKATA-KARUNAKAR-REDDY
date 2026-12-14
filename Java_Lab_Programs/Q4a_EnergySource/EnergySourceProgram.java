import java.util.Scanner;
abstract class EnergySource {
    int sourceID; String sourceName; double energyGenerated;
    EnergySource(int id,String name,double energy) {
        sourceID=id; sourceName=name; energyGenerated=energy;
    }
    abstract double calculateEfficiency();
    void display() {
        System.out.println("Source ID: "+sourceID);
        System.out.println("Source Name: "+sourceName);
        System.out.println("Energy Generated: "+energyGenerated+" kWh");
        System.out.printf("Efficiency: %.2f%%%n",calculateEfficiency());
    }
}
class SolarEnergy extends EnergySource {
    SolarEnergy(int id,String name,double energy){super(id,name,energy);}
    double calculateEfficiency(){return energyGenerated/5000.0*100;}
}
class WindEnergy extends EnergySource {
    WindEnergy(int id,String name,double energy){super(id,name,energy);}
    double calculateEfficiency(){return energyGenerated/8000.0*100;}
}
class EnergySourceProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Solar energy generated: "); double solar=sc.nextDouble();
        System.out.print("Wind energy generated: "); double wind=sc.nextDouble();
        EnergySource e=new SolarEnergy(101,"Solar Energy",solar);
        e.display();
        e=new WindEnergy(102,"Wind Energy",wind);
        e.display();
        sc.close();
    }
}
