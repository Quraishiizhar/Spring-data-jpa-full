package com.example.entity;

import java.math.BigDecimal;

import org.hibernate.annotations.NaturalId;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class Transaction {

	@EmbeddedId
	private TransactionId id;

	@NaturalId(mutable = false)
	@Column(nullable = false,unique = true)
	private BigDecimal amount;

	public TransactionId getId() {
		return id;
	}

	public void setId(TransactionId id) {
		this.id = id;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

}
