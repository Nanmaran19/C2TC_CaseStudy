package com.bs.service;

import java.util.Collection;
import java.util.List;
import com.bs.entity.Account;

public interface AccountService {
    void addAccount(Account account);
    Account findAccountById(int id);
    List<Account> getAccountsByCustomerId(int customerId);
    Collection<Account> getAllAccounts();
}
