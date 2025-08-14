package org.example;

import org.example.service.AuthService;

public class Main {
    public static void main(String[] args) {
        AuthService.getAuthService().service();

        System.out.println("Application started successfully.");

    }
}