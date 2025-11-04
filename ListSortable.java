import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListSortable<E extends Comparable<? super E>> {
    private List<E> list;

    public ListSortable(List<E> list) {
        this.list = new ArrayList<>();
    }

    public void add(E e) {
        this.list.add(e);
    }

    public void sort() {
        Collections.sort(this.list);
    }

    public void print() {
        sort();
        for (E e : list) {
            System.out.println(e + "\n");
        }
    }
}
