package com.jd.logger.example;

import com.jd.logger.annotations.DebugLog;

/**
 * Example service class to demonstrate logging.
 */
public class DemoService {

    @DebugLog(action = "ORDER_PROCESS")
    public void processOrder() {
        System.out.println("Processing order...");
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @DebugLog(action = "PAYMENT_PROCESS")
    public void processPayment() {
        System.out.println("Processing payment...");
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
