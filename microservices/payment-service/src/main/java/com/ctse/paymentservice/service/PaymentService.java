package com.ctse.paymentservice.service;

import com.ctse.paymentservice.model.Payment;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class PaymentService {

    private Map<Long, Payment> paymentStore = new HashMap<>();
    private Long idCounter = 1L;

    public PaymentService() {
        // Initialize with sample data
        Payment payment1 = new Payment(1L, 1L, 1999.98, "CREDIT_CARD", "COMPLETED", "TXN001");
        Payment payment2 = new Payment(2L, 2L, 29.99, "DEBIT_CARD", "COMPLETED", "TXN002");
        paymentStore.put(1L, payment1);
        paymentStore.put(2L, payment2);
        idCounter = 3L;
    }

    public List<Payment> getAllPayments() {
        return new java.util.ArrayList<>(paymentStore.values());
    }

    public Payment getPaymentById(Long id) {
        return paymentStore.get(id);
    }

    public Payment createPayment(Payment payment) {
        payment.setId(idCounter++);
        payment.setStatus("PENDING");
        payment.setTransactionId("TXN" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        paymentStore.put(payment.getId(), payment);
        return payment;
    }

    public Payment updatePayment(Long id, Payment paymentDetails) {
        if (paymentStore.containsKey(id)) {
            Payment payment = paymentStore.get(id);
            if (paymentDetails.getOrderId() != null)
                payment.setOrderId(paymentDetails.getOrderId());
            if (paymentDetails.getAmount() != null)
                payment.setAmount(paymentDetails.getAmount());
            if (paymentDetails.getPaymentMethod() != null)
                payment.setPaymentMethod(paymentDetails.getPaymentMethod());
            if (paymentDetails.getStatus() != null)
                payment.setStatus(paymentDetails.getStatus());
            return payment;
        }
        return null;
    }

    public boolean deletePayment(Long id) {
        return paymentStore.remove(id) != null;
    }
}
