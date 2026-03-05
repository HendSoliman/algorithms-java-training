package com.refresh.mind.interview;

import com.refresh.mind.java21features.PriceCalculator;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;




// https://learning.oreilly.com/library/view/java-8-in/9781617291999/kindle_split_013.html
// Chapter 3

// Show functional interface +
public class RuleEngine {
    public static void main(String[] args) {
        double result = calculateDiscount(new Ticket(false, true, 20));
        System.out.println(result);
    }
    
    // Execution
    static double calculateDiscount(Ticket ticket) {
        Map<Predicate<Ticket>, Function<Ticket, Double>> rules = new LinkedHashMap<>();
        rules.put(Ticket::isFirstClass, t -> t.price() * 0.10); // 10% off
        rules.put(t -> t.isLastMinute(), t -> t.price() * 0.20); // 20% off
        
        
        
        PriceCalculator calc = tax -> tax * 0.15;

        
        return rules.entrySet().stream()
                    .filter(entry -> entry.getKey().test(ticket)) // Predicate
                    .map(entry -> entry.getValue().apply(ticket)) // Function
                    .findFirst()
                    .orElse(0.0);
    }
    
    record Ticket(boolean isFirstClass, boolean isLastMinute, double price) {
    }
    
}




//----------------at java 7
//
//1 - interface DiscountRule {
//    boolean isEligible(Ticket t);
//    double calculate(Ticket t);
//}
//
//        // 2- The Configuration
//        List<DiscountRule> rules = new ArrayList<>();

// Adding a rule was incredibly verbose
//rules.add(new DiscountRule() {
//    @Override
//    public boolean isEligible(Ticket t) {
//        return t.isFirstClass();
//    }
//    @Override
//    public double calculate(Ticket t) {
//        return t.price() * 0.10;
//    }
//});
//
//        // 3- The Execution (Imperative Loop)
//        public double calculateDiscount(Ticket ticket) {
//            for (DiscountRule rule : rules) {
//                if (rule.isEligible(ticket)) {
//                    return rule.calculate(ticket);
//                }
//            }
//            return 0.0;
//        }