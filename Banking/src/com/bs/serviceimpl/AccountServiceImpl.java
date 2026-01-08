package com.bs.serviceimpl;

import java.util.*;
import com.bs.entity.Account;
import com.bs.service.AccountService;

public class AccountServiceImpl implements AccountService {

    private Map<Integer, Account> accounts = new HashMap<>();

    @Override
    public void addAccount(Account account) {

        if (account == null) {
            System.out.println("❌ Account cannot be null.");
            return;
        }

        // Prevent duplicate account IDs (safety check)
        if (accounts.containsKey(account.getAccountID())) {
            System.out.println("❌ Account already exists.");
            return;
        }

        accounts.put(account.getAccountID(), account);
    }


    @Override
    public Account findAccountById(int id) {
        return accounts.get(id);
    }

    @Override
    public List<Account> getAccountsByCustomerId(int customerId) {
        List<Account> list = new ArrayList<>();
        for (Account a : accounts.values()) {
            if (a.getCustomerID() == customerId) {
                list.add(a);
            }
        }
        return list;
    }

    @Override
    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }
}
