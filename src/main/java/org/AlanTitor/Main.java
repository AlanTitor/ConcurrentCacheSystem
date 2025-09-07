package org.AlanTitor;

public class Main {
    public static void main(String[] args) {
        Cache<String, String> cache = new CacheImpl<>();
        ThreadManager<String, String> manager = new ThreadManager<>(new CacheGarbageCollector<>(cache), cache);
        manager.startCycle();
    }
}