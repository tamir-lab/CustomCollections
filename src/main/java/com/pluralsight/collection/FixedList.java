package com.pluralsight.collection;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {
    List<T> items;
    int maxSize;

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        items = new ArrayList<>(3);
    }

    public void add(T item) {
        if (items.size() < maxSize){
            items.add(item);
        } else System.out.println("The list is full");
    }

    public List<T> getItems() {
        return items;
    }
}
