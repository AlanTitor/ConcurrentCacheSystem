package org.AlanTitor;

import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ThreadManager<T, V> {

    private final ScheduledExecutorService scheduler;
    private final CacheGarbageCollector gc;
    private final Cache<T, V> cache;

    private final int timeToRebootGcInSec = 5;

    private boolean stopCycle = false;

    public ThreadManager(CacheGarbageCollector gc, Cache<T, V> cache){
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        this.gc = gc;
        this.cache = cache;
    }

    private void startGc() {
        try {
            gc.checkGarbage();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private void startCache() throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        while (!stopCycle) {
            System.out.println("1: to cache value");
            System.out.println("2: to get cache value");
            System.out.println("3: to exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    this.cache.put(String.valueOf(scanner.nextInt()), "test", 10);
                    break;
                case 2:
                    System.out.println(this.cache.get(String.valueOf(scanner.nextInt())));
                    break;
                case 3:
                    stopCycle = true;
                    break;
                default:
                    System.out.println("Incorrect operation!");
                    break;
            }
        }
    }

    public void startCycle(){
        scheduler.scheduleWithFixedDelay(this::startGc, 0, timeToRebootGcInSec, TimeUnit.SECONDS);

        try {
            this.startCache();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        scheduler.shutdown();
        try {
            if (!this.scheduler.awaitTermination(5, TimeUnit.SECONDS)){
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
