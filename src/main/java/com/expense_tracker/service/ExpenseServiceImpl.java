package com.expense_tracker.service;

import com.expense_tracker.model.Expense;
import com.expense_tracker.utils.ExpenseDataLoader;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Profile("json")
public class ExpenseServiceImpl implements ExpenseService {
    private static final AtomicLong idCounter = new AtomicLong();

    @Override
    public List<Expense> getExpenseByDay(String date) {
        return ExpenseDataLoader
                .getExpenses()
                .stream()
                .filter(expense -> expense.getDate().equals(date)).toList();
    }

    @Override
    public List<Expense> getExpenseByCategoryAndMonth(String category, String month) {
        return ExpenseDataLoader
                .getExpenses()
                .stream()
                .filter(expense ->
                        expense.getCategory().equals(category) &&
                                expense.getDate().startsWith(month))
                .toList();
    }

    @Override
    public List<String> getAllExpenseCategories() {
        return ExpenseDataLoader
                .getExpenses()
                .stream() //convert the list into a stream (that allows to perform a sequence of operations (like filtering, mapping, reducing, etc.) on elements of a collection
                .map(Expense::getCategory) // is used to transform elements in the stream. Here it takes each Expense object and transforms it by applying the getCategory method to each one. Expense::getCategory === e->e.getCategory
                .distinct() // removes duplicate elements form the stream.
                .toList();
    }

    @Override
    public Optional<Expense> getExpenseById(Long id) {
        return ExpenseDataLoader
                .getExpenses()
                .stream()
                .filter(expense -> expense.getId().equals(id))
                .findFirst();
    }

    @Override
    public Expense addExpense(Expense expense) {
        expense.setId(idCounter.incrementAndGet());
        ExpenseDataLoader
                .getExpenses()
                .add(expense);
        return expense;
    }

    @Override
    public boolean updateExpense(Expense updatedExpense) {
        Optional<Expense> existingExpense = getExpenseById(updatedExpense.getId());
        if (existingExpense.isPresent()) {
            ExpenseDataLoader.getExpenses().remove(existingExpense.get());
            ExpenseDataLoader.getExpenses().add(updatedExpense);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteExpense(Long id) {
        // could exist or it could not exist
        Optional<Expense> existingExpense = getExpenseById(id);
        if (existingExpense.isPresent()) {
            ExpenseDataLoader.getExpenses().remove(existingExpense.get());
            return true;
        }
        return false;
    }
}
