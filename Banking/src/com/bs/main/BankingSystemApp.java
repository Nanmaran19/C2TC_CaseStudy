package com.bs.main;

import java.util.List;
import java.util.Scanner;

import com.bs.entity.Account;
import com.bs.entity.Beneficiary;
import com.bs.entity.Customer;
import com.bs.entity.Transaction;
import com.bs.service.AccountService;
import com.bs.service.BeneficiaryService;
import com.bs.service.CustomerService;
import com.bs.service.TransactionService;
import com.bs.serviceimpl.AccountServiceImpl;
import com.bs.serviceimpl.BeneficiaryServiceImpl;
import com.bs.serviceimpl.CustomerServiceImpl;
import com.bs.serviceimpl.TransactionServiceImpl;

public class BankingSystemApp {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		CustomerService customerService = new CustomerServiceImpl();
		AccountService accountService = new AccountServiceImpl();
		BeneficiaryService beneficiaryService = new BeneficiaryServiceImpl();
		TransactionService transactionService = new TransactionServiceImpl(accountService);

		int choice;

		do {
			System.out.println("\n===== BANKING SYSTEM MENU =====");
			System.out.println("1. Add Customer");
			System.out.println("2. Add Account");
			System.out.println("3. Add Beneficiary");
			System.out.println("4. Deposit");
			System.out.println("5. Withdraw");
			System.out.println("6. View Customers");
			System.out.println("7. View Accounts");
			System.out.println("8. View Transactions");
			System.out.println("9. Transfer Amount");
			System.out.println("10. View Customer by ID");
			System.out.println("11. Edit Customer Details");
			System.out.println("12. View Beneficiaries by Customer ID");

			System.out.println("0. Exit");
			System.out.print("Enter choice: ");

			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				System.out.print("Enter Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Address: ");
				String address = sc.nextLine();

				System.out.print("Enter Contact: ");
				String contact = sc.nextLine();

				Customer customer = new Customer(name, address, contact);
				customerService.addCustomer(customer);

				System.out.println("\n✅ Customer added successfully!");
				System.out.println("📄 Customer Details");
				System.out.println("---------------------------------------------------");
				System.out.println(customer);
				System.out.println("---------------------------------------------------");// 👈 PRINT DETAILS
				break;

			case 2:{
			    System.out.print("Enter Customer ID: ");
			    int custId = sc.nextInt();
			    sc.nextLine();

			    // 1️⃣ Check if customer exists
			    Customer existingCustomer = customerService.findCustomerById(custId);
			    if (existingCustomer == null) {
			        System.out.println("❌ Customer not found. Create customer first.");
			        break;
			    }

			    // 2️⃣ Account type validation
			    System.out.print("Enter Account Type (Savings/Current): ");
			    String type = sc.nextLine();

			    while (!type.equalsIgnoreCase("Savings") &&
			        !type.equalsIgnoreCase("Current")) {
			        System.out.println("❌ Invalid account type.");
			        System.out.print("Enter Account Type (Savings/Current): ");
				    type = sc.nextLine();
			    }

			    // 3️⃣ Initial balance check
			    System.out.print("Enter Initial Balance: ");
			    double balance = sc.nextDouble();

			    while (balance < 0) {
			        System.out.println("❌ Balance cannot be negative.");
			        System.out.print("Enter Initial Balance: ");
				    balance = sc.nextDouble();
			    }

			    // 4️⃣ Minimum balance rule (optional but realistic)
			    while (type.equalsIgnoreCase("Savings") && balance < 1000) {
			        System.out.println("❌ Minimum balance for Savings is 1000.");
			        System.out.print("Enter Initial Balance: ");
				    balance = sc.nextDouble();
			    }

			    Account account = new Account(custId, type, balance);
			    accountService.addAccount(account);

			    System.out.println("\n✅ Account created successfully!");
			    System.out.println("📄 Account Details:");
			    System.out.println(account);

			    break;
			}


			case 3:

			    System.out.print("Enter Customer ID: ");
			    int bcustId = sc.nextInt();
			    sc.nextLine();

			    // 1️⃣ Customer existence check
			    Customer cust = customerService.findCustomerById(bcustId);
			    if (cust == null) {
			        System.out.println("❌ Customer not found. Create customer first.");
			        break;
			    }

			    // 2️⃣ Beneficiary name check
			    System.out.print("Enter Beneficiary Name: ");
			    String bname = sc.nextLine();
			    if (bname.trim().isEmpty()) {
			        System.out.println("❌ Beneficiary name cannot be empty.");
			        break;
			    }

			    // 3️⃣ Account number validation
			    System.out.print("Enter Beneficiary Account Number: ");
			    String accNo = sc.nextLine();

			    if (!accNo.matches("\\d{9,18}")) {
			        System.out.println("❌ Invalid2 account number.");
			        break;
			    }

			    // 🔴 DUPLICATE CHECK (IMPORTANT FIX)
			    if (beneficiaryService.isDuplicateBeneficiary(bcustId, accNo)) {
			        System.out.println("❌ Beneficiary already exists for this customer.");
			        break;
			    }

			    // 4️⃣ Bank details check
			    System.out.print("Enter Bank Details: ");
			    String bank = sc.nextLine();
			    if (bank.trim().isEmpty()) {
			        System.out.println("❌ Bank details cannot be empty.");
			        break;
			    }

			    // 5️⃣ Create & add beneficiary
			    Beneficiary beneficiary =
			            new Beneficiary(bcustId, bname, accNo, bank);

			    beneficiaryService.addBeneficiary(beneficiary);

			    // 6️⃣ Print only on SUCCESS
			    System.out.println("\n✅ Beneficiary added successfully!");
			    System.out.println("📄 Beneficiary Details:");
			    System.out.println(beneficiary);

			    break;


			case 4:
				System.out.print("Enter Account ID: ");
				int depAccId = sc.nextInt();

				System.out.print("Enter Deposit Amount: ");
				double depAmt = sc.nextDouble();

				Transaction deposit = new Transaction(depAccId, "deposit", depAmt);
				transactionService.addTransaction(deposit);

				break;

			case 5:
				System.out.print("Enter Account ID: ");
				int wAccId = sc.nextInt();

				System.out.print("Enter Withdrawal Amount: ");
				double wAmt = sc.nextDouble();

				Transaction withdraw = new Transaction(wAccId, "withdrawal", wAmt);
				transactionService.addTransaction(withdraw);

				break;

			case 6:
				System.out.println("\n--- Customers ---");
				for (Customer c : customerService.getAllCustomers()) {
					System.out.println(c);
				}
				break;

			case 7:
			    System.out.print("Enter Account ID: ");
			    int accId = sc.nextInt();
			    sc.nextLine();

			    Account account = accountService.findAccountById(accId);

			    if (account == null) {
			        System.out.println("❌ Account not found.");
			    } else {
			        System.out.println("📄 Account Details:");
			        System.out.println(account);
			    }
			    break;


			case 8:
				System.out.print("Enter Account ID: ");
				int txAccId = sc.nextInt();

				List<Transaction> txList = transactionService.getTransactionsByAccountId(txAccId);

				System.out.println("\n--- Transactions ---");
				for (Transaction t : txList) {
					System.out.println(t);
				}
				break;

			case 9:
			    System.out.print("Enter FROM Account ID: ");
			    int fromId = sc.nextInt();

			    System.out.print("Enter TO Account ID: ");
			    int toId = sc.nextInt();

			    System.out.print("Enter Amount to Transfer: ");
			    double amt = sc.nextDouble();

			    transactionService.transferAmount(fromId, toId, amt);
			    break;
			case 10:
			    System.out.print("Enter Customer ID: ");
			    int viewId = sc.nextInt();
			    sc.nextLine();

			    Customer viewCustomer = customerService.findCustomerById(viewId);

			    if (viewCustomer == null) {
			        System.out.println("❌ Customer not found.");
			    } else {
			        System.out.println("📄 Customer Details:");
			        System.out.println(viewCustomer);
			    }
			    break;
			case 11:
			    System.out.print("Enter Customer ID to Edit: ");
			    int editId = sc.nextInt();
			    sc.nextLine();

			    Customer editCustomer = customerService.findCustomerById(editId);

			    if (editCustomer == null) {
			        System.out.println("❌ Customer not found.");
			        break;
			    }

			    System.out.println("📄 Current Details:");
			    System.out.println(editCustomer);

			    System.out.print("Enter New Name (leave blank to keep same): ");
			    String newName = sc.nextLine();
			    if (!newName.trim().isEmpty()) {
			        editCustomer.setName(newName);
			    }

			    System.out.print("Enter New Address (leave blank to keep same): ");
			    String newAddress = sc.nextLine();
			    if (!newAddress.trim().isEmpty()) {
			        editCustomer.setAddress(newAddress);
			    }

			    System.out.print("Enter New Contact (leave blank to keep same): ");
			    String newContact = sc.nextLine();
			    if (!newContact.trim().isEmpty()) {
			        editCustomer.setContact(newContact);
			    }

			    System.out.println("✅ Customer details updated successfully!");
			    System.out.println("📄 Updated Customer Details:");
			    System.out.println(editCustomer);

			    break;
			    
			case 12:
			    System.out.print("Enter Customer ID: ");
			    int cid = sc.nextInt();
			    sc.nextLine();

			    List<Beneficiary> list =
			            beneficiaryService.getBeneficiariesByCustomerId(cid);

			    if (list.isEmpty()) {
			        System.out.println("❌ No beneficiaries found for this customer.");
			    } else {
			        System.out.println("📄 Beneficiary List:");
			        for (Beneficiary ben : list) {
			            System.out.println("-------------------");
			            System.out.println(ben);
			        }
			    }
			    break;

			case 0:
				System.out.println("Exiting system. Thank you!");
				break;

			default:
				System.out.println("Invalid choice. Try again.");
			}

		} while (choice != 0);

		sc.close();
	}
}
