package DataStructures;

import Models.Medicine;

public class MedicineRackArray {

    private Medicine[] racks;
    private int size;

    public MedicineRackArray(int capacity) {

        racks = new Medicine[capacity];
        size = 0;
    }

    public void addMedicine(Medicine m) {

        if(size >= racks.length){
            System.out.println("Rack full!");
            return;
        }

        racks[size] = m;
        size++;

        System.out.println("Medicine placed in rack " + size);
    }

    public void displayRacks(){

        if(size == 0){
            System.out.println("No medicines in rack.");
            return;
        }

        for(int i = 0; i < size; i++){
            System.out.println("Rack " + (i+1) + " -> " + racks[i]);
        }
    }
}