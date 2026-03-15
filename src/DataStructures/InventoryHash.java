package DataStructures;

import Models.Medicine;
import java.util.HashMap;

public class InventoryHash {

    private HashMap<String, Medicine> inventory = new HashMap<>();

    public void addMedicine(Medicine medicine) {
        inventory.put(medicine.getCode(), medicine);
    }

    public Medicine getMedicine(String code) {
        return inventory.get(code);
    }
    
    public void removeMedicine(String code) {
        if(inventory.containsKey(code)) {
            inventory.remove(code);
            System.out.println("Medicine removed from inventory");
        } 
        else {
            System.out.println("Medicine not found");
        }
    }
    
    public void updateStock(String code, int quantity) {
        Medicine m = inventory.get(code);

        if(m == null) {
            System.out.println("Medicine not found");
            return;
        }

        m.setQuantity(m.getQuantity() + quantity);

        System.out.println("Stock updated. New quantity: " + m.getQuantity());
    }

    public void displayAll() {
        if(inventory.isEmpty()) {
            System.out.println("No medicines available.");
            return;
        }
        for (Medicine m : inventory.values()) {
            System.out.println(m);
        }
    }
}