package com.example.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("UPI")
public class UPIPayment extends Payment{
	
	private String upiId;

}
