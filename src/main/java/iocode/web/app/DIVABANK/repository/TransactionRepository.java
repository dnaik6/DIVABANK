package iocode.web.app.DIVABANK.repository;

import iocode.web.app.DIVABANK.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, String> {
}
