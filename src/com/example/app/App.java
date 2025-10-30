package com.example.app;

public class App {
    public static void main(String[] args) {
        String password = PasswordGenerator.generate(12);
        System.out.println("Generated password: " + password);
    }
}
