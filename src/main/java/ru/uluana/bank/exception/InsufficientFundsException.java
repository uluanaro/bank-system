package ru.uluana.bank.exception;

public class InsufficientFundsException extends RuntimeException {
    private String message;
    public InsufficientFundsException(String message) {
        this.message = message;
    }
}
