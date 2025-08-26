package com.example.virtualthread.repository;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public String findUserById(final Long id) throws InterruptedException {
        Thread.sleep(1000);
        return id + " Vinod";
    }

}
