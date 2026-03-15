package DataStructures;

import Models.Medicine;
import java.util.PriorityQueue;

public class ExpiryPriorityQueue {

    private PriorityQueue<Medicine> pq;

    public ExpiryPriorityQueue() {
        pq = new PriorityQueue<>((m1, m2) -> m1.getExpiryDate().compareTo(m2.getExpiryDate()));
    }

    public void addMedicine(Medicine m) {
        pq.add(m);
    }

    public void showAlert() {
        if (pq.isEmpty()) {
            System.out.println("No medicines in inventory");
            return;
        }

        Medicine m = pq.peek();

        System.out.println("⚠ Expiry Alert!");
        System.out.println("Medicine nearing expiry:");
        System.out.println(m);
    }

    public void displayAllAlerts() {

        if(pq.isEmpty()){
            System.out.println("No medicines in expiry list");
            return;
        }

        System.out.println("Medicines sorted by expiry:");

        for(Medicine m : pq){
            System.out.println(m);
        }
    }
}