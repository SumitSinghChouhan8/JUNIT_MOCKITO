package com.junit.prac.practicetest;

import com.junit.prac.practice.CensusService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.ValueSources;

import static org.junit.jupiter.api.Assertions.*;

public class CensusServiceTest {
private  CensusService cs;

@BeforeEach
public void setUpCreated(){
    cs=new CensusService();
}
@AfterEach
public void setUpDestroy(){
    cs=null;
}

    @Test
    //@RepeatedTest(5)
    public void testExportData(){

        assertEquals("data exported",cs.exportData());
    }
    @Test
    public void testIsOddFalse(){
        assertFalse(cs.isOdd(4));
    }
    @Test
    public void testIsOddTrue(){
    assertTrue(cs.isOdd(5));
    }

    @ParameterizedTest
    @ValueSource(ints={1,3,5,7,9})
    public void isODD( int i){
    assertTrue(cs.isOdd(i));
    }
}
