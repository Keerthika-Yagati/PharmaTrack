package DataStructures;

import Models.Prescription;
import java.util.LinkedList;

public class PrescriptionHistoryList {

    private LinkedList<Prescription> history = new LinkedList<>();

    public void addHistory(Prescription p) {
        history.add(p);
    }

    public void displayHistory() {

        if(history.isEmpty()){
            System.out.println("No prescription history");
            return;
        }

        for(Prescription p : history){
            System.out.println(p);
        }
    }
}