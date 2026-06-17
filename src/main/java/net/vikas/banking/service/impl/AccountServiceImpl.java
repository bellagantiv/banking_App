package net.vikas.banking.service.impl;

import net.vikas.banking.dto.AccountDto;
import net.vikas.banking.entity.Account;
import net.vikas.banking.exception.AccountException;
import net.vikas.banking.mapper.AccountMapper;
import net.vikas.banking.repository.AccountRepository;
import net.vikas.banking.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;

//    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.maptoAccount(accountDto);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.maptoAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {

      Account   account =   accountRepository
              .findById(id)
              .orElseThrow(() -> new AccountException("Account does not exist"));
        return AccountMapper.maptoAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {
        Account   account =   accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exist"));

        double total = account.getBalance() + amount;
        account.setBalance(total);
      Account savedAccount =  accountRepository.save(account);

        return AccountMapper.maptoAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {

        Account   account =   accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exist"));

        if (account.getBalance() < amount ) {
            throw new RuntimeException("Insufficient funds");
        }
        double total = account.getBalance() - amount;
        account.setBalance(total);
        Account savedAccount =  accountRepository.save(account);
        return AccountMapper.maptoAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map(account -> AccountMapper.maptoAccountDto(account))
                .collect(Collectors.toList());

    }

    @Override
    public void deleteAccount(Long id) {
        Account   account =   accountRepository
                .findById(id)
                .orElseThrow(() -> new AccountException("Account does not exist"));

        accountRepository.deleteById(id);

    }
}
