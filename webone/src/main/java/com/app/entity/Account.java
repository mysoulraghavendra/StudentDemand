package com.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "account")
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int acno;
	private String name;
	
	private double balance_amount;
	
	
	
	
	

	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

	public Account(String name, double balance_amount) {
		super();
		this.name = name;
		this.balance_amount = balance_amount;
	}




	public int getAcno() {
		return acno;
	}

	public void setAcno(int acno) {
		this.acno = acno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance_amount() {
		return balance_amount;
	}

	public void setBalance_amount(double balance_amount) {
		this.balance_amount = balance_amount;
	}
	
	
	
}
