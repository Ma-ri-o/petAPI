package com.example.petapi.util;

import java.time.LocalDateTime;
import java.util.UUID;

public class TransactionUtil {

    private TransactionUtil() { /* utility no instanciar */ }

    public static String generateTransactionId() {
        return UUID.randomUUID().toString(); // UUID.randomUUID
    }

    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }
}
