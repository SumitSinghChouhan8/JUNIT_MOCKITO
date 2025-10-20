package com.junit.prac.mockitoTest.servicetest;

import com.junit.prac.mockito.dao.ILoginDAO;
import com.junit.prac.mockito.service.ILoginMgmtServiceImpl;
import com.junit.prac.mockito.service.IloginMgmtService;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ILoginMgmtServiceTestAnno {
    @InjectMocks
    private  ILoginMgmtServiceImpl loginService;
    @Mock
    private  ILoginDAO loginDAOMock;
    @Spy
    private  ILoginDAO loginDAOSpy;

/*Note : In place of   MockitoAnnotations.openMocks(this) we can use @ExtendWith(MockitoExtension.class) above the class 
    because it is class level annotaton*/
    
    public ILoginMgmtServiceTestAnno() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testLoginWithValidCreadentials(){
      //  Mockito.when(loginDAOMock.authenticate("raja","rani")).thenReturn(1);
       // assertTrue(loginService.login("raja","rani"));
        BDDMockito.given(loginDAOMock.authenticate("raja","rani")).willReturn(1);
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

        loginService.registerUser("raja","admin");
        loginService.registerUser("suresh","visitor");
        loginService.registerUser("jani","");

        Mockito.verify(loginDAOSpy,Mockito.times(1)).addUser("raja","admin");//check the above register method calls addUser(-,-)is called for 1 time internally or not for the inputs "raja","admin"
        Mockito.verify(loginDAOSpy,Mockito.times(0)).addUser("suresh","visitor");
        Mockito.verify(loginDAOSpy,Mockito.never()).addUser("jani","");

    }
}
