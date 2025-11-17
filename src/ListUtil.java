import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

class ListUtil {
    public static <T extends Comparable<T>> List<T> sort(List<T> list) {
        List<T> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        return sortedList;
    }
}

