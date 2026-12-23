package com.edutech.progressive.dao;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.entity.Transactions;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {

    @Override
    public List<Transactions> getAllTransactions() throws SQLException {
        List<Transactions> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions";
        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Transactions transaction = new Transactions();
                transaction.setTransactionId(rs.getInt("transaction_id"));
                Accounts account = new Accounts();
                account.setAccountId(rs.getInt("account_id"));
                transaction.setAccountId(rs.getInt("account_id"));
                transaction.setAmount(rs.getDouble("amount"));
                transaction.setTransactionType(rs.getString("transaction_type"));
                transaction.setTransactionDate(rs.getTimestamp("transaction_date"));
                transactions.add(transaction);
            }
        }
        return transactions;
    }

    @Override
    public Transactions getTransactionById(int transactionId) throws SQLException {
        String sql = "SELECT * FROM transactions WHERE transaction_id = ?";
        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, transactionId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Transactions transaction = new Transactions();
                    transaction.setTransactionId(rs.getInt("transaction_id"));
                    Accounts account = new Accounts();
                    account.setAccountId(rs.getInt("account_id"));
                    transaction.setAccountId(rs.getInt("account_id"));
                    transaction.setAmount(rs.getDouble("amount"));
                    transaction.setTransactionType(rs.getString("transaction_type"));
                    transaction.setTransactionDate(rs.getTimestamp("transaction_date"));
                    return transaction;
                }
            }
        }
        return null;
    }

    @Override
    public int addTransaction(Transactions transaction) throws SQLException {
        String sql = "INSERT INTO transactions (account_id, amount, transaction_type, transaction_date) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, transaction.getAccountId());
            ps.setDouble(2, transaction.getAmount());
            ps.setString(3, transaction.getTransactionType());
            ps.setTimestamp(4, new Timestamp(transaction.getTransactionDate().getTime()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    transaction.setTransactionId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    @Override
    public void updateTransaction(Transactions transaction) throws SQLException {
        String sql = "UPDATE transactions SET account_id = ?, amount = ?, transaction_type = ?, transaction_date = ? WHERE transaction_id = ?";
        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, transaction.getAccountId());
            ps.setDouble(2, transaction.getAmount());
            ps.setString(3, transaction.getTransactionType());
            ps.setTimestamp(4, new Timestamp(transaction.getTransactionDate().getTime()));
            ps.setInt(5, transaction.getTransactionId());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteTransaction(int transactionId) throws SQLException {
        String sql = "DELETE FROM transactions WHERE transaction_id = ?";
        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, transactionId);
            ps.executeUpdate();
        }
    }
}