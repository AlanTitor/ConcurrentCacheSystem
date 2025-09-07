package org.AlanTitor;

import java.util.concurrent.TimeUnit;

public interface CacheLock {
    boolean tryLock(long time, TimeUnit unit) throws InterruptedException;
    void unlock();
}
