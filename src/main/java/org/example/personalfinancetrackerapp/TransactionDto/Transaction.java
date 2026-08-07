package org.example.personalfinancetrackerapp.TransactionDto;

import java.util.Objects;

public class Transaction {

    private Integer id;
    private String type;
    private Long balance;

    public Transaction() {
    }

    public Transaction(Integer id, String type, Long balance) {
        this.id = id;
        this.type = type;
        this.balance = balance;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getBalance() {
        return balance;
    }

    public void setBalance(Long balance) {
        this.balance = balance;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id) && Objects.equals(type, that.type) && Objects.equals(balance, that.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, balance);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", balance=" + balance +
                '}';
    }
}