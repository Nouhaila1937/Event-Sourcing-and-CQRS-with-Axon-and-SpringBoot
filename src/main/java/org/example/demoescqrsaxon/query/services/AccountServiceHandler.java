package org.example.demoescqrsaxon.query.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.example.demoescqrsaxon.commanapi.enums.OperationType;
import org.example.demoescqrsaxon.commanapi.events.AccountActivatedEvent;
import org.example.demoescqrsaxon.commanapi.events.AccountCreatedEvent;
import org.example.demoescqrsaxon.commanapi.events.AccountCreditedEvent;
import org.example.demoescqrsaxon.commanapi.events.AccountDebitedEvent;
import org.example.demoescqrsaxon.commanapi.queries.GetAccountByIdQuery;
import org.example.demoescqrsaxon.commanapi.queries.GetAllAccountsQuery;
import org.example.demoescqrsaxon.query.entities.Account;
import org.example.demoescqrsaxon.query.entities.Operation;
import org.example.demoescqrsaxon.query.repositories.AccountRepository;
import org.example.demoescqrsaxon.query.repositories.OperationRepository;
import org.springframework.stereotype.Service;


import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
@Transactional
public class AccountServiceHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;
    @EventHandler
    public void on(AccountCreatedEvent event) {
        log.info("********************");
        log.info("AccountCreatedEvent received");
        Account account = Account.builder()
                .id(event.getId())
                .balance(event.getInitialBalance())
                .currency(event.getCurrency())
                .status(event.getStatus())
                .build();
        accountRepository.save(account);
    }
    @EventHandler
    public void on(AccountActivatedEvent event) {
        log.info("********************");
        log.info("AccountActivatedEvent received");
        Account account = accountRepository.findById(event.getId()).get();
        account.setStatus(event.getStatus());
    }
    @EventHandler
    public void on(AccountCreditedEvent event) {
        log.info("********************");
        log.info("AccountCreditedEvent received");
        Account account = accountRepository.findById(event.getId()).get();
        Operation operation = Operation.builder()
                .amount(event.getAmount())
                .date(new Date()) // a ne pas faire. Il faut ajouter l'attribut date dans AccounCreditedEvent
                .type(OperationType.CREDIT)
                .account(account)
                .build();
        operationRepository.save(operation);
        account.setBalance(account.getBalance() + event.getAmount());
        accountRepository.save(account);
    }
    @EventHandler
    public void on(AccountDebitedEvent event) {
        log.info("********************");
        log.info("AccountDebitedEvent received");
        Account account = accountRepository.findById(event.getId()).get();
        Operation operation = Operation.builder()
                .amount(event.getAmount())
                .date(new Date()) // a ne pas faire. Il faut ajouter l'attribut date dans AccountDebitedEvent
                .type(OperationType.DEBIT)
                .account(account)
                .build();
        operationRepository.save(operation);
        account.setBalance(account.getBalance() - event.getAmount());
        accountRepository.save(account);
    }

    @QueryHandler
    public List<Account> on(GetAllAccountsQuery query){
        return accountRepository.findAll();
    }
    @QueryHandler
    public Account on(GetAccountByIdQuery query){
        return accountRepository.findById(query.getId()).get();
    }
}