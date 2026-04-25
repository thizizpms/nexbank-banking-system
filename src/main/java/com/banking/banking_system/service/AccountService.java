package com.banking.banking_system.service;

import com.banking.banking_system.model.Account;
import com.banking.banking_system.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    // Create new account
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    // Get account by ID
    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found!"));
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Deposit money
    public Account deposit(Long id, double amount) {
        Account account = getAccount(id);
        account.setBalance(account.getBalance() + amount);
        return accountRepository.save(account);
    }

    // Withdraw money
    public Account withdraw(Long id, double amount) {
        Account account = getAccount(id);
        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }
        account.setBalance(account.getBalance() - amount);
        return accountRepository.save(account);
    }

    // Delete account
    public void deleteAccount(Long id) {
        Account account = getAccount(id);
        accountRepository.delete(account);
    }
}