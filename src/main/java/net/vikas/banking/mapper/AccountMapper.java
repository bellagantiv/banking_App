package net.vikas.banking.mapper;

import net.vikas.banking.dto.AccountDto;
import net.vikas.banking.entity.Account;

public class AccountMapper {

    public static Account maptoAccount(AccountDto accountDto) {
        Account account = new Account(
//                accountDto.getId(),
//                accountDto.getAccountHolderName(),
//                accountDto.getBalance()
                accountDto.id(),
                accountDto.accountHolderName(),
                accountDto.balance()
        );
        return account;
    }

    public static AccountDto maptoAccountDto(Account account) {
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
