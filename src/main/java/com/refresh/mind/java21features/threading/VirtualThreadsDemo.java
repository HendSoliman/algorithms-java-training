//
//START:
//        VirtualThread #21  ─mounted on→  worker-3
//
//        (sleep / DB wait)
//        VirtualThread #21  ─parks→ carrier freed
//
//        RESUME:
//        VirtualThread #21  ─mounted on→  worker-6

package com.refresh.mind.java21features.threading;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;

/**
 * (1) Request comes in
 *     │
 *     ▼
 * (2) Create a Virtual Thread (cheap)
 *     │
 *     ▼
 * (3) Virtual thread is mounted on a Carrier (OS) thread
 *     │
 *     ▼
 * (4) Do CPU work (parse/validate)
 *     │
 *     ▼
 * (5) Call DB (BLOCKING)
 *     ├─ Virtual thread PARKS ✅
 *     └─ Carrier thread is freed immediately ✅
 *        (can run other virtual threads)
 *     │
 *     ▼
 * (6) DB returns
 *     │
 *     ▼
 * (7) Virtual thread becomes runnable
 *     │
 *     ▼
 * (8) It mounts on ANY available carrier thread (not guaranteed same one)
 *     │
 *     ▼
 * (9) Continue + respond
 */
public class VirtualThreadsDemo {
    public static void main(String[] args) throws Exception {
        
        int requests = 1000;
        CountDownLatch done = new CountDownLatch(requests);
        
        Instant startAll = Instant.now();
        
        try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
            
            for (int i = 0; i < requests; i++) {
                int id = i;
                exec.submit(() -> {
                    try {
                        handleRequest(id, startAll);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    } finally {
                        done.countDown();
                    }
                });
            }
            
            // Wait for all requests to complete
            done.await();
        }
        
        Instant endAll = Instant.now();
        System.out.println(
                "\nTOTAL TIME for " + requests + " requests = " +
                        Duration.between(startAll, endAll).toMillis() + " ms"
        );
    }
    
    static void handleRequest(int id, Instant base) throws InterruptedException {
        
        log("START ", id, base);
        
        // Simulate blocking DB call
        Thread.sleep(200);
        
        log("RESUME", id, base);
    }
    
    static void log(String phase, int id, Instant base) {
        long elapsed = Duration.between(base, Instant.now()).toMillis();
        System.out.printf(
                "[%4d ms] req=%02d %-6s vt=%s carrier=%s%n",
                elapsed,
                id,
                phase,
                Thread.currentThread(),
                carrierInfo()
        );
    }
    
    // Carrier thread identity isn't exposed directly, but this gives a hint
    static String carrierInfo() {
        return Thread.currentThread().getThreadGroup().getName();
    }
}