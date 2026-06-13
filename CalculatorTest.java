/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1cd23is042;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author HP
 */
import junit.framework.TestCase;

public class CalculatorTest extends TestCase {

    Calculator cal = new Calculator();
     public void testDivide() {
        assertEquals(2, cal.divide(6, 3));
    }
    
      public void testDivideByZero() {
        try {
            cal.divide(10, 0);
            fail("Expected ArithmeticException was not thrown");
        } catch (ArithmeticException e) {
            assertTrue(true);
        }
    }

    public void testAdd() {
        assertEquals(4, cal.add(2, 3));
    }
     public void testMultiply() {
        assertEquals(6, cal.multiply(2, 3));
    }

    public void testSubtract() {
        assertEquals(1, cal.subtract(3, 2));
    }

   
  
}


