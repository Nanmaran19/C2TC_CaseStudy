package com.bs.entity;

public class Beneficiary {

    private static int idCounter = 1;

    private int beneficiaryID;
    private int customerID;
    private String name;
    private String accountNumber;
    private String bankDetails;

    public Beneficiary(int customerID, String name,
                       String accountNumber, String bankDetails) {

        this.beneficiaryID = idCounter++;
        this.customerID = customerID;
        this.name = name;
        this.accountNumber = accountNumber;
        this.bankDetails = bankDetails;
    }

    public int getBeneficiaryID() {
        return beneficiaryID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getBankDetails() {
        return bankDetails;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBankDetails(String bankDetails) {
        this.bankDetails = bankDetails;
    }

    @Override
    public String toString() {
        return "Beneficiary ID: " + beneficiaryID +
               "\nName: " + name +
               "\nAccount No: " + accountNumber +
               "\nBank: " + bankDetails;
    }
}