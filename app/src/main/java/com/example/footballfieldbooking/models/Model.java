package com.example.footballfieldbooking.models;
public class Model {
    public double calculateBookingTotal(double hourlyRate, int hours) {
        double subtotal = hourlyRate * hours;
        double discount = 0;
        if (hours >= 2) {
            discount = subtotal * 0.10;
        }
        return subtotal - discount;
    }
}