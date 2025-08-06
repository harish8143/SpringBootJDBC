package com.ReadingData;

public class customers {
	private int accountNumber;
	private String name;
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "customers [accountNumber=" + accountNumber + ", name=" + name + "]";
	}
	

}
