package com.bs.entity;

public class Account {

    private static int idCounter = 1001;

    private int accountID;
    private int customerID;
    private String type;
    private double balance;

    public Account(int customerID, String type, double balance) {
        this.accountID = idCounter++;
        this.customerID = customerID;
        this.type = type;
        this.balance = balance;
    }

    public int getAccountID() { return accountID; }
    public int getCustomerID() { return customerID; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account ID: " + accountID +
               "\nCustomer ID: " + customerID +
               "\nType: " + type +
               "\nBalance: " + balance;
    }

	public static int getIdCounter() {
		return idCounter;
	}

	public static void setIdCounter(int idCounter) {
		Account.idCounter = idCounter;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setAccountID(int accountID) {
		this.accountID = accountID;
	}

	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}
}
