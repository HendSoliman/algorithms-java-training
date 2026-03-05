package com.refresh.mind.interview;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Futures {
    
    
    public static void main(String[] args) {
        System.out.println("Java version = " + Runtime.version());
        
        System.out.println("Working Thread is: " +  Thread.currentThread());
        try (ExecutorService virtual =
                     Executors.newVirtualThreadPerTaskExecutor()) {
            
            CompletableFuture<String> future =
                    CompletableFuture.supplyAsync(Futures::findUser, virtual);
            
             future.thenAccept(System.out::println);
        }
        
        ExecutorService executor = Executors.newFixedThreadPool(5);
        CompletableFuture.supplyAsync(Futures::findUserPoints, executor).thenAccept(System.out::println);
        

    
    }
      static String  findUser(){
          System.out.println("findUser Thread is: " +  Thread.currentThread());
          return "Hend" ;
      }
    static int findUserPoints(){
        System.out.println("findUserPoints Thread is: " +  Thread.currentThread().getName());
        return 5  ;
    }
    
    
    
    
}
