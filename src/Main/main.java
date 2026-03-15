package Main;

import Models.*;
import Services.*;
import DataStructures.*;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryHash inventoryHash = new InventoryHash();
        InventoryService inventoryService = new InventoryService(inventoryHash);

        PrescriptionQueue prescriptionQueue = new PrescriptionQueue();
        PrescriptionHistoryList historyList = new PrescriptionHistoryList();

        UndoStack undoStack = new UndoStack();
        ExpiryPriorityQueue expiryQueue = new ExpiryPriorityQueue();

        MedicineRackArray rackArray = new MedicineRackArray(20);
        SupplierCircularQueue supplierQueue = new SupplierCircularQueue(10);

        MedicineSorter sorter = new MedicineSorter();

        while (true) {

            System.out.println("\n===== PharmaTrack System =====");
            System.out.println("1. Add Medicine");
            System.out.println("2. Prescription Module");
            System.out.println("3. Show Inventory");
            System.out.println("4. Expiry Alert");
            System.out.println("5. Remove Medicine");
            System.out.println("6. Update Stock");
            System.out.println("7. Show All Expiry Alerts");
            System.out.println("8. Show Prescription Queue");
            System.out.println("9. Undo Last Action");
            System.out.println("10. Show Rack Layout");
            System.out.println("11. Show Prescription History");
            System.out.println("12. Add Supplier");
            System.out.println("13. Process Supplier Delivery");
            System.out.println("14. Show Suppliers");
            System.out.println("15. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Code:");
                    String code = sc.next();

                    System.out.println("Enter Name:");
                    String name = sc.next();

                    System.out.println("Enter Quantity:");
                    int qty = sc.nextInt();

                    System.out.println("Enter Expiry Year:");
                    int year = sc.nextInt();

                    Medicine m = new Medicine(code, name, qty, LocalDate.of(year, 12, 31));

                    inventoryService.addMedicine(m);
                    expiryQueue.addMedicine(m);
                    rackArray.addMedicine(m);

                    undoStack.pushAction("Added Medicine " + code);

                    break;

                case 2:

                    System.out.println("Enter Prescription ID:");
                    String pid = sc.next();

                    System.out.println("Enter Medicine Code:");
                    String mcode = sc.next();

                    System.out.println("Enter Quantity:");
                    int q = sc.nextInt();

                    Medicine med = inventoryHash.getMedicine(mcode);

                    if (med == null) {
                        System.out.println("Medicine not found in inventory!");
                        break;
                    }

                    if (med.getQuantity() < q) {
                        System.out.println("Not enough stock available!");
                        break;
                    }

                    Prescription p = new Prescription(pid, mcode, q);

                    prescriptionQueue.addPrescription(p);
                    historyList.addHistory(p);

                    med.setQuantity(med.getQuantity() - q);

                    System.out.println("Prescription added to queue");

                    break;

                case 3:
                    inventoryService.showInventory();
                    break;

                case 4:
                    expiryQueue.showAlert();
                    break;

                case 5:

                    System.out.println("Enter Medicine Code to remove:");
                    String removeCode = sc.next();

                    inventoryHash.removeMedicine(removeCode);
                    undoStack.pushAction("Removed Medicine " + removeCode);

                    break;

                case 6:

                    System.out.println("Enter Medicine Code:");
                    String updateCode = sc.next();

                    System.out.println("Enter Quantity to add:");
                    int addQty = sc.nextInt();

                    inventoryHash.updateStock(updateCode, addQty);

                    undoStack.pushAction("Updated Stock for " + updateCode);

                    break;

                case 7:
                    expiryQueue.displayAllAlerts();
                    break;

                case 8:

                    System.out.println("Prescription Queue:");
                    prescriptionQueue.displayQueue();

                    break;

                case 9:
                    undoStack.undo();
                    break;

                case 10:
                    rackArray.displayRacks();
                    break;

                case 11:
                    historyList.displayHistory();
                    break;

                case 12:
                    System.out.println("Enter Supplier Name:");
                    String supplierName = sc.next();
                    Supplier newSupplier = new Supplier(supplierName);

                    // Example: add medicines this supplier will deliver
                    System.out.println("Enter number of medicines this supplier will deliver:");
                    int medCount = sc.nextInt();
                    for(int i=0; i<medCount; i++){
                        System.out.println("Enter Medicine Code:");
                        String medCode = sc.next();
                        System.out.println("Enter Quantity:");
                        int medQty = sc.nextInt();
                        newSupplier.addDelivery(medCode, medQty);
                    }

                    supplierQueue.addSupplier(newSupplier);
                    break;

                case 13:
                    supplierQueue.processDelivery(inventoryHash);
                    break;
                    
                case 14:
                    supplierQueue.displaySuppliers();
                    break;

                case 15:

                    System.out.println("Exiting System...");
                    System.exit(0);

                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}