package com.junit.prac.mockito.service;

import com.junit.prac.mockito.dao.ILoginDAO;

public class ILoginMgmtServiceImpl implements IloginMgmtService{
   private ILoginDAO loginDAO;

    public ILoginMgmtServiceImpl(ILoginDAO loginDAO) {
        this.loginDAO = loginDAO;
    }

    @Override
    public boolean login(String username, String password) {
        if(username.equals("")||password.equals("")){
            throw new IllegalArgumentException("EMPTY CREDENTIALS");
        }
        int count=loginDAO.authenticate(username,password);
        System.out.println("count "+count);
if (count==0){
    return false;
}
else {
    return true;
}


    }
    public String registerUser(String user,String role){
        if (!role.equalsIgnoreCase("") && !role.equalsIgnoreCase("visitor")){
            loginDAO.addUser(user,role);
            return "USER ADDED";
        }else {
            return "USER NOT ADDED";
        }
    }
}
