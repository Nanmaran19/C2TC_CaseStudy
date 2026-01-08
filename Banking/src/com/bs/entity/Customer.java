package com.bs.entity;

public class Customer {

    private static int idCounter = 1;

    private int customerID;
    private String name;
    private String address;
    private String contact;

    public Customer(String name, String address, String contact) {
        this.customerID = idCounter++;
        this.name = name;
        this.address = address;
        this.contact = contact;
    }

    public int getCustomerID() { return customerID; }
    

    public static int getIdCounter() {
		return idCounter;
	}

	public static void setIdCounter(int idCounter) {
		Customer.idCounter = idCounter;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}

	@Override
    public String toString() {
        return "Customer ID: " + customerID +
               "\nName: " + name +
               "\nAddress: " + address +
               "\nContact: " + contact;
    }

	
}
