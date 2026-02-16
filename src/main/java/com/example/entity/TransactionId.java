package com.example.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public class TransactionId implements Serializable {

	
	private static final long serialVersionUID = 1L;
	
	
	private String accountNumber;
	private String transactionRef;

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof TransactionId))
			return false;
		TransactionId that = (TransactionId) o;
		return Objects.equals(accountNumber, that.accountNumber) && Objects.equals(transactionRef, that.transactionRef);
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountNumber, transactionRef);
	}

}
