package com.demo.Hotelbookingemanagement.dto;

import java.time.LocalDateTime;
import com.demo.Hotelbookingemanagement.enums.PaymentStatus;

public class PaymentDto {
    private Long id;
    private String transactionId;
    private Double amount;
    private LocalDateTime paymentDate;
    private PaymentStatus status;

    public PaymentDto(Long id, String transactionId, Double amount, LocalDateTime paymentDate, PaymentStatus status) {
        this.id = id;
        this.transactionId = transactionId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = status;
    }

	public PaymentDto() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}
    
    

    // Getters and Setters
	
	
}