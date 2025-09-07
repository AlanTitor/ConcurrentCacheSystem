package org.AlanTitor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class CacheImpl<T, V> implements Cache<T, V>, CacheLock{

    private final Map<T, Node<V>> cache;
    private final ReentrantLock lock;

    public CacheImpl(){
        this.lock = new ReentrantLock();
        this.cache = new ConcurrentHashMap<>();
    }

    @Override
    public void put(T key, V value, int ttlSeconds) {
        cache.put(key, new Node<V>(value, ttlSeconds));
    }

    @Override
    public V get(T key) {
        if(key == null){
            throw new IllegalArgumentException("Key is Null!");
        }
        return cache.get(key).getValue();
    }

    @Override
    public void remove(T key) {
        cache.remove(key);
    }

    @Override
    public int size() {
        return cache.size();
    }

    @Override
    public Map<T, Node<V>> getCache() {
        return cache;
    }

    @Override
    public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
        return lock.tryLock(time, unit);
    }

    @Override
    public void unlock() {
        if(lock.isHeldByCurrentThread()){
            lock.unlock();
        }
    }
}
