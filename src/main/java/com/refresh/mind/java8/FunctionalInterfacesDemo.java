package com.refresh.mind.java8;
import java.util.function .*;

public class FunctionalInterfacesDemo {

        
        /* ---------------- SUPPLIER ---------------- */
        // Produces a value, takes no input
        
        // BEFORE (anonymous class)
        Supplier<String> supplierBefore = new Supplier<>() {
            @Override
            public String get() {
                return "Hello Supplier";
            }
        };
        
        // AFTER (lambda)
        Supplier<String> supplierAfter = () -> "Hello Supplier";
        
        
        /* ---------------- CONSUMER ---------------- */
        // Consumes a value, returns nothing
        
        // BEFORE
        Consumer<String> consumerBefore = new Consumer<>() {
            @Override
            public void accept(String value) {
                System.out.println("Consumed: " + value);
            }
        };
        
        // AFTER
        Consumer<String> consumerAfter = value ->
                System.out.println("Consumed: " + value);
        
        
        /* ---------------- FUNCTION ---------------- */
        // Takes input and returns output
        
        // BEFORE
        Function<String, Integer> functionBefore = new Function<>() {
            @Override
            public Integer apply(String value) {
                return value.length();
            }
        };
        
        // AFTER
        Function<String, Integer> functionAfter = value -> value.length();
        
        
        
        /* ---------------- PREDICATE ---------------- */
        // Takes input and returns boolean
        
        // BEFORE
        Predicate<String> predicateBefore = new Predicate<>() {
            @Override
            public boolean test(String value) {
                return value.isEmpty();
            }
        };
        
        // AFTER
        Predicate<String> predicateAfter = value -> value.isEmpty();
    }
