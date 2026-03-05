package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RemoveElementTest {
    
    
    
    @Test
    void removeElement_1(){
        
        int [] nums = {3,2,2,3};
        int element = 3;
       
        int [] expectedNum = {2,2,3,3};
        int expectedK=2;
        assertEquals(2,RemoveElement.removeElemntAsyn(nums,element).join() );
        
       int [] nums2 = {0,1,2,2,3,0,4,2} ;
        int [] expectedNum2 = {0,1,3,0,4,2,2,2};
        int expectedK2=5;
        assertEquals(5,RemoveElement.removeElement(nums2,2) );
        
        
    }
}