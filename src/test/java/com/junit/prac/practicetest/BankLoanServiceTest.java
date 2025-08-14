package com.junit.prac.practicetest;

import com.junit.prac.practice.BankLoanService;
import org.junit.jupiter.api.*;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(value = MethodOrderer.OrderAnnotation.class)
public class BankLoanServiceTest {
   private static BankLoanService bankLoanService;
    @BeforeAll
    public static void setUp(){
        System.out.println("BankLoanService object created setUp");
        bankLoanService=new BankLoanService();
    }

@AfterAll
public static void setUpEnd(){
    System.out.println("End setUp");
    bankLoanService=null;
}
    @Test
    @DisplayName("Testing with valid inputs")
    @Order(2)
    @Tag("DEV")
    public void testCalcSimpleInterestAmount(){
        System.out.println("BankLoanService object created testCalcSimpleInterestAmount");

       float actualResult= bankLoanService.calcSimpleInterestAmount(1000.00f,12.34f,3);

        assertEquals(370.20001220703125,actualResult);

    }
    @Test
    @Order(3)
    @Tag("UAT")
    public void testCalcSimpleInterestAmount_EXCEPTION(){
        System.out.println("BankLoanService object created testCalcSimpleInterestAmount_EXCEPTION");
       assertThrows(IllegalArgumentException.class,()->bankLoanService.calcSimpleInterestAmount(0,0,0));

    }
    @Test
    @Disabled
    @Order(1)
    @Tag("DEV")
    public void testCalcSimpleInterestAmount_TIMEOUT(){
        System.out.println("BankLoanService object created testCalcSimpleInterestAmount_TIMEOUT");
        assertTimeout(Duration.ofMillis(20000),

                ()->bankLoanService.calcSimpleInterestAmount(1234,56,12));

    }


}
