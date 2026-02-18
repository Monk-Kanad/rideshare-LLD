package org.monks.models;

public class Payment {

    private Integer paymentId;
    private Ride ride;
    private double amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    public Payment(Integer paymentId, Ride ride, double amount, PaymentMethod paymentMethod) {
        this.paymentId = paymentId;
        this.ride = ride;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public void process() {
        paymentStatus = PaymentStatus.COMPLETED;
        System.out.println("Payment processed: $" + amount + " via " + paymentMethod);
    }
}
