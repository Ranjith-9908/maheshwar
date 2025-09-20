package com.ranjith.DAO;

import java.util.List;

import com.ranjith.beans.Transaction;

public interface TransactionDAO {
	boolean addTransaction(Transaction transaction); // Record new transaction

	Transaction getTransactionById(int transactionId); // Fetch by transactionId

	Transaction getTransactionByOrderId(int orderId); // Fetch by orderId

	List<Transaction> getAllTransactions(); // Admin view of all transactions

	boolean updateTransactionStatus(int txnId, String status); // Update status (Pending → Completed)
}
