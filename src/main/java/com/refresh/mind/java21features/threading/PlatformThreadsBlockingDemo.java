package com.refresh.mind.java21features.threading;

import java.util.concurrent.*;

public class PlatformThreadsBlockingDemo {
    
    public static void main(String[] args) throws Exception {
        int tomcatThreads = 200;       // like maxThreads
        int incomingRequests = 1000;
        
        ExecutorService requestPool = Executors.newFixedThreadPool(tomcatThreads);
        
        CountDownLatch done = new CountDownLatch(incomingRequests);
        
        for (int i = 0; i < incomingRequests; i++) {
            int id = i;
            requestPool.submit(() -> {
                try {
                    // Simulate blocking DB call
                    Thread.sleep(200);
                } catch (InterruptedException ignored) {
                } finally {
                    done.countDown();
                }
            });
        }
        
        // If you print queue size, you'll see it grows because only 200 run at a time
        if (requestPool instanceof ThreadPoolExecutor tpe) {
            System.out.println("Queued tasks right after submit: " + tpe.getQueue().size());
        }
        
        done.await();
        requestPool.shutdown();
    }
}
