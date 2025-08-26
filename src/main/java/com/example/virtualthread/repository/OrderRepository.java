package com.example.virtualthread.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public int countOrdersForUser(final Long userId) throws InterruptedException {
        Thread.sleep(1500);
        return 100;
    }
}
