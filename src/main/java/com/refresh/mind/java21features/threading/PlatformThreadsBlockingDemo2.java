package com.refresh.mind.java21features.threading;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.*;
import java.util.concurrent.Executors;


/**
 * (1) Request comes in
 *     │
 *     ▼
 * (2) Take OS thread from pool (e.g., 200)
 *     │
 *     ▼
 * (3) Do CPU work (parse/validate)
 *     │
 *     ▼
 * (4) Call DB (BLOCKING)
 *     └── OS thread is stuck waiting ❌
 *         (cannot run other requests)
 *     │
 *     ▼
 * (5) DB returns
 *     │
 *     ▼
 * (6) Same OS thread resumes
 *     │
 *     ▼
 * (7) Respond + release OS thread back to pool
 */
public class PlatformThreadsBlockingDemo2 {

        public static void main(String[] args) throws Exception {
            
            int requests = 1000;
            int platformThreads = 8; // try 8 then 200
            
            ExecutorService exec = Executors.newFixedThreadPool(platformThreads);
            
            CountDownLatch done = new CountDownLatch(requests);
            Instant startAll = Instant.now();
            
            for (int i = 0; i < requests; i++) {
                int id = i;
                exec.submit(() -> {
                    try {
                        handleRequest(id, startAll);
                    } catch (InterruptedException ignored) {
                    } finally {
                        done.countDown();
                    }
                });
            }
            
            done.await();
            Instant endAll = Instant.now();
            
            System.out.println("TOTAL TIME = " +
                    Duration.between(startAll, endAll).toMillis() + " ms");
            
            exec.shutdown();
        }
        
        static void handleRequest(int id, Instant base) throws InterruptedException {
            log("START ", id, base);
            
            // Simulate blocking DB call
            Thread.sleep(200);
            
            log("RESUME", id, base);
        }
        
        static void log(String phase, int id, Instant base) {
            long delta = Duration.between(base, Instant.now()).toMillis();
            System.out.printf("[%4d ms] req=%02d %-6s thread=%s%n",
                    delta, id, phase, Thread.currentThread().getName());
        }
    }
