package Models;

import java.time.LocalDate;

public class Medicine {

    private String code;
    private String name;
    private int quantity;
    private LocalDate expiryDate;

    public Medicine(String code, String name, int quantity, LocalDate expiryDate) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String toString() {
        return code + " | " + name + " | Qty: " + quantity + " | Exp: " + expiryDate;
    }
}