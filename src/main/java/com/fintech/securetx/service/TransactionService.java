package com.fintech.securetx.service;

import com.fintech.securetx.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rut tien thanh cong: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyen khoan thanh cong den " + toUser + ", so tien " + amount;
    }

    public String getBalance(String accountId) {
        return "So du tai khoan " + accountId + " la 1000000";
    }
}

