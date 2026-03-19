package com.example.calc.service;

import org.springframework.stereotype.Service;

@Service
public class calcService {

    public double sum(double a, double b) {
        return a + b;
    }

    public double subs(double a, double b) {
        return a - b;
    }

    public double multi(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if ( b == 0) {
            throw new ArithmeticException("No es posible dividir por cero");
        }
        return a/b;
    }
}
