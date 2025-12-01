import java.util.ArrayList;

// Generics
public class MyList<T> {
//    Array
    ArrayList<T> list = new ArrayList<>();

    public void insert_data(T data) {
        list.add(data);
    }

    public void showAllData() {
        for (int i = 0; i < list.toArray().length; i++) {
            System.out.println(list.get(i));
        }
    }
}
