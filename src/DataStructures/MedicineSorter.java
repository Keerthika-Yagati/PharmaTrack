package DataStructures;

import Models.Medicine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MedicineSorter {

    public void sortByExpiry(ArrayList<Medicine> list) {

        Collections.sort(list, Comparator.comparing(Medicine::getExpiryDate));

        System.out.println("Medicines sorted by expiry date:");

        for(Medicine m : list){
            System.out.println(m);
        }
    }

    public void sortByQuantity(ArrayList<Medicine> list){

        Collections.sort(list, Comparator.comparing(Medicine::getQuantity));

        System.out.println("Medicines sorted by quantity:");

        for(Medicine m : list){
            System.out.println(m);
        }
    }
}