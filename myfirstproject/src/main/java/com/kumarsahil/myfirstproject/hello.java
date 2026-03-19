package com.kumarsahil.myfirstproject;

import org.springframework.stereotype.Component;

@Component
public class hello {
    public String pay(){
        String payment="razerpay";
        System.out.print("Payment from "+payment);
        return payment;
    }
}
