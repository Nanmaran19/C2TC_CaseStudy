package com.bs.service;

import java.util.Collection;
import java.util.List;
import com.bs.entity.Transaction;

public interface TransactionService {

    void addTransaction(Transaction transaction);

    void transferAmount(int fromAccountId, int toAccountId, double amount);

    List<Transaction> getTransactionsByAccountId(int accountId);

    Collection<Transaction> getAllTransactions();
}
