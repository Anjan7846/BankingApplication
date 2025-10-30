package com.example.banking.controller;

import com.example.banking.dto.AccountDTO;
import com.example.banking.service.AccountService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {

    // Logger instance to log important actions and errors
    private static final Logger logger = LoggerFactory.getLogger(AccountController.class);

    private final AccountService service;

    // Constructor-based dependency injection (preferred for immutability and testability)
    public AccountController(AccountService service) {
        this.service = service;
    }

    /**
     * Fetch all account details.
     * Example: GET /api/accounts
     */
    @GetMapping
    public ResponseEntity<List<AccountDTO>> getAll() {
        logger.info("Fetching all accounts from the database...");
        List<AccountDTO> accounts = service.getAllAccounts();

        // If no accounts exist, return an empty list with 200 OK
        if (accounts.isEmpty()) {
            logger.warn("No accounts found in the system.");
        }
        return ResponseEntity.ok(accounts);
    }

    /**
     * Fetch a specific account by its ID.
     * Example: GET /api/accounts/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<AccountDTO> getById(@PathVariable Long id) {
        logger.info("Fetching account details for ID: {}", id);

        // Validate ID before proceeding
        if (id <= 0) {
            logger.error("Invalid account ID provided: {}", id);
            return ResponseEntity.badRequest().build();
        }

        AccountDTO account = service.getAccountById(id);
        logger.info("Successfully fetched account: {}", account.getAccountNumber());
        return ResponseEntity.ok(account);
    }

    /**
     * Create a new account.
     * Example: POST /api/accounts
     */
    @PostMapping
    public ResponseEntity<AccountDTO> create(@Valid @RequestBody AccountDTO dto) {
        logger.info("Creating new account for holder: {}", dto.getHolderName());

        // Business logic: Prevent duplicate account creation for same account number
        if (service.existsByAccountNumber(dto.getAccountNumber())) {
            logger.warn("Account creation failed: Account number {} already exists.", dto.getAccountNumber());
            return ResponseEntity.status(409).build(); // 409 Conflict
        }

        AccountDTO created = service.createAccount(dto);
        logger.info("Account created successfully with ID: {}", created.getId());

        // Return HTTP 201 Created with location header
        return ResponseEntity.created(URI.create("/api/accounts/" + created.getId())).body(created);
    }

    /**
     * Update an existing account.
     * Example: PUT /api/accounts/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<AccountDTO> update(@PathVariable Long id, @Valid @RequestBody AccountDTO dto) {
        logger.info("Updating account ID: {}", id);

        // Validate ID existence before update
        if (!service.existsById(id)) {
            logger.error("Account update failed: No account found with ID {}", id);
            return ResponseEntity.notFound().build();
        }

        AccountDTO updated = service.updateAccount(id, dto);
        logger.info("Account updated successfully for ID: {}", id);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete an account by ID.
     * Example: DELETE /api/accounts/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        logger.info("Attempting to delete account with ID: {}", id);

        // Validate ID before deletion
        if (!service.existsById(id)) {
            logger.error("Account deletion failed: No account found with ID {}", id);
            return ResponseEntity.notFound().build();
        }

        service.deleteAccount(id);
        logger.info("Account deleted successfully for ID: {}", id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }
}
