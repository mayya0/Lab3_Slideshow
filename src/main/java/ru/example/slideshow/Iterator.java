package ru.example.slideshow;

import java.util.List;

public class Iterator<T> {
    private List<T> items;
    private int position = 0;

    public Iterator(List<T> items) {
        this.items = items;
    }

    public boolean hasNext() {
        return !items.isEmpty();
    }

    public T next() {
        if (items.isEmpty()) return null;
        position = (position + 1) % items.size();
        return items.get(position);
    }

    public T previous() {
        if (items.isEmpty()) return null;
        position = (position - 1 + items.size()) % items.size();
        return items.get(position);
    }

    public T first() {
        if (items.isEmpty()) return null;
        position = 0;
        return items.get(position);
    }

    public T last() {
        if (items.isEmpty()) return null;
        position = items.size() - 1;
        return items.get(position);
    }

    public T current() {
        if (items.isEmpty()) return null;
        return items.get(position);
    }

    public int getCurrentIndex() {
        return position + 1;
    }

    public int getTotalCount() {
        return items.size();
    }

    public void setItems(List<T> newItems) {
        this.items = newItems;
        this.position = 0;
    }
}