package Services;

import Models.Medicine;
import DataStructures.InventoryHash;

public class InventoryService {

    private InventoryHash inventory;

    // Constructor
    public InventoryService(InventoryHash inventory) {
        this.inventory = inventory;
    }

    // Add a medicine to inventory
    public void addMedicine(Medicine m) {
        inventory.addMedicine(m);
        System.out.println("Medicine added: " + m.getName());
    }

    // Show all medicines in inventory
    public void showInventory() {
        inventory.displayAll();
    }

    // Search for a medicine by code
    public void searchMedicine(String code) {
        Medicine m = inventory.getMedicine(code);

        if (m == null) {
            System.out.println("Medicine not found in inventory!");
        } else {
            System.out.println("Medicine available:");
            System.out.println("Code: " + m.getCode());
            System.out.println("Name: " + m.getName());
            System.out.println("Quantity: " + m.getQuantity());
            System.out.println("Expiry: " + m.getExpiryDate());
        }
    }

    // Optional: Get medicine by code (for prescription module)
    public Medicine getMedicine(String code) {
        return inventory.getMedicine(code);
    }
}