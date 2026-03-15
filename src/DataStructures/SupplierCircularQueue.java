package DataStructures;

public class SupplierCircularQueue {

    private Supplier[] suppliers;
    private int front, rear, size, capacity;

    public SupplierCircularQueue(int capacity) {
        this.capacity = capacity;
        suppliers = new Supplier[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void addSupplier(Supplier supplier) {
        if(size == capacity){
            System.out.println("Supplier queue full");
            return;
        }

        rear = (rear + 1) % capacity;
        suppliers[rear] = supplier;
        size++;

        System.out.println("Supplier added: " + supplier.getName());
    }

    // Process delivery: update inventory automatically
    public void processDelivery(InventoryHash inventory) {
        if(size == 0){
            System.out.println("No suppliers available");
            return;
        }

        Supplier supplier = suppliers[front];
        System.out.println("Processing delivery from: " + supplier.getName());

        for(String code : supplier.getDeliveries().keySet()){
            int qty = supplier.getDeliveries().get(code);
            inventory.updateStock(code, qty);
            System.out.println("Added " + qty + " units of " + code + " to stock");
        }

        front = (front + 1) % capacity;
        size--;
    }

    public void displaySuppliers() {
        if(size == 0){
            System.out.println("No suppliers in queue");
            return;
        }

        System.out.println("Supplier Queue:");
        int i = front;
        for(int count = 0; count < size; count++){
            System.out.println(suppliers[i].getName());
            i = (i + 1) % capacity;
        }
    }
}