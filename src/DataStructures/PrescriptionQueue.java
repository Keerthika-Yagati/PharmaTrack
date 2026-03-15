package DataStructures;

import Models.Prescription;
import java.util.LinkedList;
import java.util.Queue;

public class PrescriptionQueue {

    private Queue<Prescription> queue = new LinkedList<>();

    public void addPrescription(Prescription p) {
        queue.add(p);
    }

    public Prescription processPrescription() {
        return queue.poll();
    }

    public void displayQueue() {
        if(queue.isEmpty()){
            System.out.println("No pending prescriptions.");
            return;
        }
        for (Prescription p : queue) {
            System.out.println(p);
        }
    }
}