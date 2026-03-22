package module6;

import java.util.Comparator;

public class RollNoComparator implements Comparator<Student> {

    public int compare(Student a, Student b) {
        return a.getRollno() - b.getRollno();
    }
}
