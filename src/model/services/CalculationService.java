package model.services;

import java.util.List;

public class CalculationService {

    public static <T extends Comparable<T>> T max (List<T> list){
        if (list.isEmpty()){
            throw new IllegalStateException("List can't be empty.");
        }
        T max = list.getFirst();
        for (T t: list){
            if (t.compareTo(max) > 0){
                max = t;
            }
        }


        return max;
    }

}
