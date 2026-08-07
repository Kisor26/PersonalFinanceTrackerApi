package org.example.personalfinancetrackerapp.Controller;


import org.example.personalfinancetrackerapp.TransactionDto.Transaction;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class UserController {
    private final List<Transaction> transactionList=new ArrayList<>();

    @GetMapping
    public List<Transaction> getAllTransactions(){
        return transactionList;
    }

    @GetMapping("/{id}")
    public Transaction getTransactionByID(@PathVariable Integer id){
        for(Transaction transaction:transactionList){
            if(transaction.getId().equals(id)){
                return transaction;
            }
        }
        return null;
    }

    @PostMapping
    public Transaction addTransaction(@RequestBody Transaction transaction){
        for(Transaction transaction1:transactionList){
            if(transaction1.getId().equals(transaction.getId())){
                throw new IllegalArgumentException("Transaction id is already Exists!");
            }
        }

        transactionList.add(transaction);
        return transaction;

    }

    @DeleteMapping("/{id}")
    public void deleteTransaction(@PathVariable Integer id){
       transactionList.removeIf(t->t.getId().equals(id));

    }

}
