/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ticketbookingsystem;

public class Payment {
    private String paymentId;
    private double amount;
    private String paymentMethod;
    private boolean paid;

    public Payment(String paymentId, double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paid = false;
    }

    public boolean processPayment() {
        paid = true;
        return true;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public boolean isPaid() {
        return paid;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
               ", Amount: $" + amount +
               ", Method: " + paymentMethod +
               ", Paid: " + paid;
    }
}
