package me.imlinuxenjoyer.budgettracker;

public class TransactionNotFoundException extends RuntimeException {
    public TransactionNotFoundException(Long id) {
        super("Transaction with id " +  id + " not found");
    }
}
