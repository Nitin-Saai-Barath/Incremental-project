package com.edutech.progressive.entity;
 
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;
 
import javax.persistence.CascadeType;

import javax.persistence.Entity;

import javax.persistence.GeneratedValue;

import javax.persistence.GenerationType;

import javax.persistence.Id;

import javax.persistence.JoinColumn;

import javax.persistence.ManyToOne;

import javax.persistence.OneToMany;
 
@Entity

public class Accounts implements Comparable<Accounts> {
 
    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int accountId;
 
    private double balance;
 
    @ManyToOne

    @JoinColumn(name = "customerId")

    private Customers customer;
 
    @JsonIgnore

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)

    private List<Transactions> transactions;
 
    public Accounts() {

    }
 
    public Accounts(int accountId, int customerId, double balance) {

        this.accountId = accountId;

        setCustomerId(customerId);

        this.balance = balance;

    }
 
    public int getAccountId() {

        return accountId;

    }
 
    public void setAccountId(int accountId) {

        this.accountId = accountId;

    }
 
    public int getCustomerId() {

        return customer != null ? customer.getCustomerId() : 0;

    }
 
    public void setCustomerId(int customerId) {

        if (this.customer == null) {

            this.customer = new Customers();

        }

        this.customer.setCustomerId(customerId);

    }
 
    public Customers getCustomer() {

        return customer;

    }
 
    public void setCustomer(Customers customer) {

        this.customer = customer;

    }
 
    public double getBalance() {

        return balance;

    }
 
    public void setBalance(double balance) {

        this.balance = balance;

    }
 
    public List<Transactions> getTransactions() {

        return transactions;

    }
 
    public void setTransactions(List<Transactions> transactions) {

        this.transactions = transactions;

    }
 
    @Override

    public int compareTo(Accounts otherAccounts) {

        return Double.compare(this.balance, otherAccounts.getBalance());

    }

}
 