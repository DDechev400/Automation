package Generic;

import javax.swing.*;

public class Pair<K, V> {
    private V value;
    private K key;

    public Pair(K key, V value) {
        this.value = value;
        this.key = key;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    //@Override
    //public Spring


}

/*
Create a generic class Pair<K, V> with getKey() and getValue(). Make a Pair<String, Integer> (test name, duration in ms)
Write a generic method <T> T firstOrDefault(List<T> list, T defaultValue)
Write a generic method <T> void printAll(List<T> items) and call it with a List<String> and a List<Integer>
*/