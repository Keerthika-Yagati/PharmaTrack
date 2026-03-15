package DataStructures;

import java.util.HashMap;
import java.util.Map;

public class Supplier {
    private String name;
    private Map<String, Integer> deliveries; // medicineCode -> quantity

    public Supplier(String name) {
        this.name = name;
        this.deliveries = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getDeliveries() {
        return deliveries;
    }

    // Add a delivery for this supplier
    public void addDelivery(String medicineCode, int quantity) {
        deliveries.put(medicineCode, deliveries.getOrDefault(medicineCode, 0) + quantity);
    }
}