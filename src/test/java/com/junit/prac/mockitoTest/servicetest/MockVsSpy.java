package com.junit.prac.mockitoTest.servicetest;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

public class MockVsSpy {
    @Test
    public void testList(){
        List<String>listMock= Mockito.mock(ArrayList.class);
       // List<String>listSpy= Mockito.spy(ArrayList.class);
        //also for spy we can write in this way also
        List<String>listSpy= Mockito.spy(new ArrayList());
        listMock.add("table");
        listSpy.add("table");
        Mockito.when(listMock.size()).thenReturn(10);//stubbing on mock object
        Mockito.when(listSpy.size()).thenReturn(10);//stubbing on spy object
        //also do this way
    //    Mockito.doReturn(10).when(listSpy).size();//stubbing on spy object

        //but below one is wrong way it will give UnfinishedStubbingException
        //Mockito.doReturn(10).when(listSpy.size());
        System.out.println(listMock.size()+"   "+listSpy.size());
    }
}
