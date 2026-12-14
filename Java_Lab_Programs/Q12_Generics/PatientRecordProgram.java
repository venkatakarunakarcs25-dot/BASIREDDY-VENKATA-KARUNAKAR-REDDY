import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
class PatientRecord<T1,T2> {
    T1 patientID; T2 doctorAssigned;
    void addRecord(T1 id,T2 doctor){patientID=id;doctorAssigned=doctor;}
    void displayRecord(){
        System.out.println("Patient ID: "+patientID);
        System.out.println("Doctor Assigned: "+doctorAssigned);
    }
}
class PatientRecordProgram {
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        PatientRecord<String,String> p=new PatientRecord<>();
        System.out.print("Enter Patient ID: ");String id=br.readLine();
        System.out.print("Enter Doctor Assigned: ");String doctor=br.readLine();
        p.addRecord(id,doctor);
        System.out.println("\nPatient Record:");p.displayRecord();
    }
}
