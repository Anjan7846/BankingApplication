package com.example.banking.service;


import com.example.banking.dto.AccountDTO;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class AccountService {


    private final AccountRepository repository;


    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }


    public List<AccountDTO> getAllAccounts() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }


    public AccountDTO getAccountById(Long id) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));
        return toDto(acc);
    }


    @Transactional
    public AccountDTO createAccount(AccountDTO dto) {
        Account account = Account.builder()
                .ownerName(dto.getOwnerName())
                .accountType(dto.getAccountType())
                .balance(dto.getBalance())
                .createdAt(LocalDateTime.now())
                .build();
        Account saved = repository.save(account);
        return toDto(saved);
    }


    @Transactional
    public AccountDTO updateAccount(Long id, AccountDTO dto) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));


        account.setOwnerName(dto.getOwnerName());
        account.setAccountType(dto.getAccountType());
        account.setBalance(dto.getBalance());


        Account updated = repository.save(account);
        return toDto(updated);
    }


    @Transactional
    public void deleteAccount(Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id " + id));
        repository.delete(account);
    }


    private AccountDTO toDto(Account account) {
        return AccountDTO.builder()
                .id(account.getId())
                .ownerName(account.getOwnerName())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .build();
    }
}