import java.util.LinkedList;

public class Cache<T> {
    private LinkedList<T> items;
    private int maxSize;

    public Cache(int maxSize) {
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }

