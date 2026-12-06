package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.*;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest extends App {

    @Test 
    public void testSample(){
        assertEquals(5, add(2, 3));
    }
    
}
