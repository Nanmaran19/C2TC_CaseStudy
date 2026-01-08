package com.bs.serviceimpl;

import java.util.*;
import com.bs.entity.Account;
import com.bs.entity.Transaction;
import com.bs.service.AccountService;
import com.bs.service.TransactionService;

public class TransactionServiceImpl implements TransactionService {

    private Map<Integer, Transaction> transactions = new HashMap<>();
    private AccountService accountService;

    public TransactionServiceImpl(AccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public void addTransaction(Transaction transaction) {

        transactions.put(transaction.getTransactionID(), transaction);

        Account acc = accountService.findAccountById(transaction.getAccountID());

        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        if (transaction.getType().equalsIgnoreCase("deposit")) {
            acc.setBalance(acc.getBalance() + transaction.getAmount());
            System.out.println("Deposit successful!");

        } else if (transaction.getType().equalsIgnoreCase("withdrawal")) {

            if (acc.getBalance() >= transaction.getAmount()) {
                acc.setBalance(acc.getBalance() - transaction.getAmount());
                System.out.println("Amount withdrawed \n Balance: "+acc.getBalance());
            } else {
                System.out.println("Insufficient balance.");
            }
        }
        
    }

    @Override
    public List<Transaction> getTransactionsByAccountId(int accountId) {
        List<Transaction> list = new ArrayList<>();
        for (Transaction t : transactions.values()) {
            if (t.getAccountID() == accountId) {
                list.add(t);
            }
        }
        return list;
    }

    @Override
    public Collection<Transaction> getAllTransactions() {
        return transactions.values();
    }
    @Override
    public void transferAmount(int fromAccountId, int toAccountId, double amount) {

        Account fromAcc = accountService.findAccountById(fromAccountId);
        Account toAcc = accountService.findAccountById(toAccountId);

        if (fromAcc == null || toAcc == null) {
            System.out.println("❌ One or both accounts not found.");
            return;
        }

        if (fromAcc.getBalance() < amount) {
            System.out.println("❌ Insufficient balance for transfer.");
            return;
        }

        // Withdraw from sender
        fromAcc.setBalance(fromAcc.getBalance() - amount);
        Transaction withdrawTx =
                new Transaction(fromAccountId, "transfer-debit", amount);
        transactions.put(withdrawTx.getTransactionID(), withdrawTx);

        // Deposit to receiver
        toAcc.setBalance(toAcc.getBalance() + amount);
        Transaction depositTx =
                new Transaction(toAccountId, "transfer-credit", amount);
        transactions.put(depositTx.getTransactionID(), depositTx);

        System.out.println("✅ Transfer successful!");
        System.out.println("📤 From Account: " + fromAcc.getAccountID());
        System.out.println("📥 To Account: " + toAcc.getAccountID());
        System.out.println("💰 Amount: " + amount);
    }

}
