package com.junit.prac.mockitoTest.servicetest;

import com.junit.prac.mockito.dao.ILoginDAO;
import com.junit.prac.mockito.service.ILoginMgmtServiceImpl;
import com.junit.prac.mockito.service.IloginMgmtService;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ILoginMgmtServiceTest {

    private static IloginMgmtService loginService;
    private static ILoginDAO loginDAOMock;

@BeforeAll
    public static void setUpOnce(){
    //create mock or fake opject
    loginDAOMock= Mockito.mock(ILoginDAO.class);

    //create service class object
    loginService=new ILoginMgmtServiceImpl(loginDAOMock);

    System.out.println(loginDAOMock.getClass()+"  "+ Arrays.toString(loginDAOMock.getClass().getInterfaces()));
}

@AfterAll
    public static void setUpClear(){
    loginDAOMock=null;
    loginService=null;
    }

    @Test
    public void testLoginWithValidCreadentials(){
    Mockito.when(loginDAOMock.authenticate("raja","rani")).thenReturn(1);
      assertTrue(loginService.login("raja","rani"));
    }
    @Test
    public void testLoginWithInValidCreadentials(){
        Mockito.when(loginDAOMock.authenticate("raja","rani")).thenReturn(0);
        assertFalse(loginService.login("raja","rani"));
    }
    @Test
    public void testLoginWitheXCEPTION(){
      assertThrows(IllegalArgumentException.class,()->loginService.login("",""));
    }
@Test
    public void testRegisterUserwithSpy(){
    ILoginDAO iLoginDAOSyp=Mockito.spy(ILoginDAO.class);
    IloginMgmtService iloginMgmtService=new ILoginMgmtServiceImpl(iLoginDAOSyp);
    iloginMgmtService.registerUser("raja","admin");
    iloginMgmtService.registerUser("suresh","visitor");
    iloginMgmtService.registerUser("jani","");

    Mockito.verify(iLoginDAOSyp,Mockito.times(1)).addUser("raja","admin");//check the above register method calls addUser(-,-)is called for 1 time internally or not for the inputs "raja","admin"
        Mockito.verify(iLoginDAOSyp,Mockito.times(0)).addUser("suresh","visitor");
        Mockito.verify(iLoginDAOSyp,Mockito.never()).addUser("jani","");

    }
}
