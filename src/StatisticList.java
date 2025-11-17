import java.util.List;

public class StatisticList<T> {
    // private List list = new List<E>(List<E> list) {
    // };
    private List list;
    private T value;

    public StatisticList(T value) {
        this.value = value;
    }

    public void add(T Value) {

    }

    public double getAverage() throws EmptyListException {
        try {

        } catch (NullPointerException e) {
            throw new EmptyListException(".");
        }
        return 0;
    }

    public T getMin() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("List kosong, Tidak dapat mencari nilai minimum.");
        }

        T min = list.get(0);
        for (T value : list) {
            if (value.compareTo(min) < 0) {
                min = value;
            }
        }
        return min;
    }

    public T getMax() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("List kosong, Tidak dapat mencari nilai maximum.");
        }

        T max = list.get(0);
        for (T value : list) {
            if (value.compareTo(max) < 0) {
                max = value;
            }
        }
        return max;
    }

    public double getMedian() throws EmptyListException{
        if(list.isEmpty()){
            throw new EmptyListException("List kosong, tidak dapat mencari nilai tengah");
        }
        
    }

}

// public class Box<T> {
// private T value;

// public Box(T value){
// this.value = value;
// }

// public T getValue(){
// return value;
// }

// public void setValue(T value){
// this.value = value;
// }

// }
