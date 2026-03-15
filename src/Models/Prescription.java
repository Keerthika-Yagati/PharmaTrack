package Models;

public class Prescription {

    private String prescriptionId;
    private String medicineCode;
    private int quantity;

    public Prescription(String prescriptionId, String medicineCode, int quantity) {
        this.prescriptionId = prescriptionId;
        this.medicineCode = medicineCode;
        this.quantity = quantity;
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getMedicineCode() { return medicineCode; }
    public int getQuantity() { return quantity; }

    public String toString() {
        return prescriptionId + " -> " + medicineCode + " Qty: " + quantity;
    }
}