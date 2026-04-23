package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.ExpenseCategory;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ExpenseCategoryRepository extends JpaRepository<ExpenseCategory, Long> {
	@Modifying
	@Transactional
	void deleteByExpenseId(Long expenseId);
	
	 @Modifying
	 @Transactional
	 void deleteByExpenseIdAndCategoryId(Long expenseId, Long categoryId);

}
