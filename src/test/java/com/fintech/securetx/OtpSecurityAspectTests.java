package com.fintech.securetx;

import com.fintech.securetx.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class OtpSecurityAspectTests {

    @Autowired
    private TransactionService transactionService;

    @Test
    void withdraw_success_whenOtpIsValid() {
        String result = transactionService.withdraw(200_000, "123456");

        assertEquals("Rut tien thanh cong: 200000.0", result);
    }

    @Test
    void transfer_blocked_whenOtpIsWrong() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> transactionService.transfer("userB", 500_000, "999999"));

        assertEquals("OTP verification failed", ex.getMessage());
    }

    @Test
    void withdraw_blocked_whenOtpIsBlank() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> transactionService.withdraw(100_000, " "));

        assertEquals("OTP is required: value cannot be null or blank", ex.getMessage());
    }

    @Test
    void getBalance_doesNotRequireOtp() {
        String result = transactionService.getBalance("ACC001");

        assertEquals("So du tai khoan ACC001 la 1000000", result);
    }
}

