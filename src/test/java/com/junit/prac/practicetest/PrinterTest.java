package com.junit.prac.practicetest;

import com.junit.prac.practice.Printer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PrinterTest {
    @Test
    public void testSingleton(){
        Printer p1=Printer.getInstance();
        Printer p2=Printer.getInstance();
        assertSame(p1,p2);
        assertNotNull(p1);
        assertNotNull(p2);

//if you want to intentially fail the condition
        /*if(p1!=null||p2!=null){
            fail("p1,p2 must not be null");
        }*/
    }
}
