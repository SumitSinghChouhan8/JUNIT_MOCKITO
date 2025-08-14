package com.junit.prac.practice;

public class BankLoanService
{

    public float calcSimpleInterestAmount(float amt,float rate,float intime){
        if(amt<=0||rate<=0||intime<=0){
            throw new IllegalArgumentException("INVALID INPUTS");
        }
        /*try{
            Thread.sleep(10000);
        }catch (Exception e){
            e.printStackTrace();
        }*/

        return (amt*rate*intime)/100.0f;
    }
}
