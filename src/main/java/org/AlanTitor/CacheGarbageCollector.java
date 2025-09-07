package org.AlanTitor;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class CacheGarbageCollector<T, V> implements CacheLock{
    private final ReentrantLock lock;
    private final Cache<T, V> cache;

    public CacheGarbageCollector(Cache<T, V> cache){
        this.lock = new ReentrantLock();
        this.cache = cache;
    }

    public void checkGarbage() throws InterruptedException {
        try{
            if(cache.size() <= 0){
                return;
            }

            cache.getCache().entrySet()
                    .removeIf(entry -> {
                        try {
                            return entry.getValue() != null && entry.getValue().isExpired();
                        }catch (Throwable e){
                            e.printStackTrace();
                            return false;
                        }
                    });
        }catch (Throwable e){
            e.printStackTrace();
        }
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
