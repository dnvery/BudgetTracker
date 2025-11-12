package me.imlinuxenjoyer.budgettracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    public List<Transaction> getTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id).orElseThrow(() -> new TransactionNotFoundException(id));
    }

    public Transaction updateTransaction(Long id, Transaction newTransaction) {
        return transactionRepository.findById(id).map(transaction -> {
            transaction.setDate(newTransaction.getDate());
            transaction.setDescription(newTransaction.getDescription());
            transaction.setAmount(newTransaction.getAmount());
            transaction.setType(newTransaction.getType());
            transaction.setCategory(newTransaction.getCategory());
            return transactionRepository.save(transaction);
        }).orElseGet(() -> {
            return transactionRepository.save(newTransaction);
        });
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }
}
