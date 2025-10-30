package com.example.banking.service;

import com.example.banking.dto.AccountDTO;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountService {

    // Logger to track method calls and errors
    private static final Logger logger = LoggerFactory.getLogger(AccountService.class);

    private final AccountRepository repository;

    // Constructor-based dependency injection
    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    /**
     * Fetch all accounts from the database.
     * Includes mapping from entity -> DTO.
     */
    public List<AccountDTO> getAllAccounts() {
        logger.info("Fetching all accounts from repository...");

        List<Account> accounts = repository.findAll();

        if (accounts.isEmpty()) {
            logger.warn("No accounts found in the database.");
        }

        return accounts.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Fetch account details by ID.
     * Throws ResourceNotFoundException if ID not found.
     */
    public AccountDTO getAccountById(Long id) {
        logger.info("Fetching account with ID: {}", id);

        Account acc = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Account not found for ID: {}", id);
                    return new ResourceNotFoundException("Account not found with id " + id);
                });

        return toDto(acc);
    }

    /**
     * Create a new account with validation and timestamps.
     * Ensures no duplicate account numbers exist.
     */
    @Transactional
    public AccountDTO createAccount(AccountDTO dto) {
        logger.info("Attempting to create a new account for owner: {}", dto.getOwnerName());

        // Prevent duplicate account number creation
        if (repository.existsByAccountNumber(dto.getAccountNumber())) {
            logger.error("Account creation failed: Account number {} already exists", dto.getAccountNumber());
            throw new IllegalArgumentException("Account number already exists: " + dto.getAccountNumber());
        }

        // Additional validation: balance cannot be negative
        if (dto.getBalance() < 0) {
            logger.error("Invalid balance: {}. Cannot create account with negative balance.", dto.getBalance());
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        // Create account entity with timestamps
        Account account = Account.builder()
                .ownerName(dto.getOwnerName())
                .accountType(dto.getAccountType())
                .accountNumber(dto.getAccountNumber())
                .balance(dto.getBalance())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .isActive(true) // new field for logical deletion or status
                .build();

        Account saved = repository.save(account);
        logger.info("Account created successfully for owner: {}", dto.getOwnerName());

        return toDto(saved);
    }

    /**
     * Update an existing account.
     * Supports partial updates for flexibility.
     */
    @Transactional
    public AccountDTO updateAccount(Long id, AccountDTO dto) {
        logger.info("Updating account with ID: {}", id);

        Account account = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Account update failed: No account found with ID {}", id);
                    return new ResourceNotFoundException("Account not found with id " + id);
                });

        // Update only non-null fields (partial update logic)
        if (dto.getOwnerName() != null) account.setOwnerName(dto.getOwnerName());
        if (dto.getAccountType() != null) account.setAccountType(dto.getAccountType());
        if (dto.getBalance() != null && dto.getBalance() >= 0) {
            account.setBalance(dto.getBalance());
        }

        account.setUpdatedAt(LocalDateTime.now()); // track last modified time

        Account updated = repository.save(account);
        logger.info("Account successfully updated for ID: {}", id);

        return toDto(updated);
    }

    /**
     * Soft delete an account — marks as inactive instead of removing from DB.
     * This is safer for auditing and traceability.
     */
    @Transactional
    public void deleteAccount(Long id) {
        logger.info("Attempting to delete account with ID: {}", id);

        Account account = repository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Account deletion failed: No account found with ID {}", id);
                    return new ResourceNotFoundException("Account not found with id " + id);
                });

        // Instead of deleting permanently, mark inactive
        account.setActive(false);
        account.setUpdatedAt(LocalDateTime.now());
        repository.save(account);

        logger.info("Account with ID {} has been deactivated.", id);
    }

    /**
     * Check if an account with the given ID exists.
     */
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    /**
     * Check if an account with the given account number exists.
     */
    public boolean existsByAccountNumber(String accountNumber) {
        return repository.existsByAccountNumber(accountNumber);
    }

    /**
     * Convert entity -> DTO for response layer.
     */
    private AccountDTO toDto(Account account) {
        return AccountDTO.builder()
                .id(account.getId())
                .ownerName(account.getOwnerName())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .createdAt(account.getCreatedAt())
                .updatedAt(account.getUpdatedAt())
                .isActive(account.isActive())
                .build();
    }
}
