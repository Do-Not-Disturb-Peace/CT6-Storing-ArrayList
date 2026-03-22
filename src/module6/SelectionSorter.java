package module6;

import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSorter {

    public static void selectionSort(ArrayList<Student> list, Comparator<Student> comparator) {

        for (int i = 0; i < list.size() - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < list.size(); j++) {

                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            Student temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }
    }
}