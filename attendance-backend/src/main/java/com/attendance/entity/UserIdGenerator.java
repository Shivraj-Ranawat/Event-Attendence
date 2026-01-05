package com.attendance.entity;

import java.util.concurrent.atomic.AtomicInteger;

public class UserIdGenerator {

    private static final String clgCode ="0818";
    private static AtomicInteger serialCounter = new AtomicInteger(1000);
    public String getUserId(String branchCode,String batchYear){
     int SerialNo = serialCounter.getAndIncrement();
     String serialStr =String.format("%04d",SerialNo);
     return clgCode+branchCode+batchYear+serialStr;
    }
}
