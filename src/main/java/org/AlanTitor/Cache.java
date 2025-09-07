package org.AlanTitor;

import java.util.Map;

public interface Cache<T, V> {
    void put(T key, V value, int ttlSeconds);
    V get(T key);
    void remove(T key);
    int size();
    Map<T, Node<V>> getCache();
}
