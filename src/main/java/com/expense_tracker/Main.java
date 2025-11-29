package com.expense_tracker;

import com.expense_tracker.model.Expense;
import com.expense_tracker.utils.ExpenseDataLoader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }


    @Override
    public void run(String... args) throws Exception {
        List<Expense> exceptions = ExpenseDataLoader.getExpenses();
        exceptions.forEach(System.out::println);
    }
}