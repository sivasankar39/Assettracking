package com.example.assettracking.service;

public interface AuthService {
    String login(String username, String password);
    String logout();
}