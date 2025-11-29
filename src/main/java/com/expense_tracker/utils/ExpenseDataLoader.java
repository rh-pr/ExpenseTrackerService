package com.expense_tracker.utils;

import com.expense_tracker.model.Expense;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExpenseDataLoader {
    private static List<Expense> expenses = new ArrayList<>();

    @PostConstruct
    public void init() {
        ObjectMapper objectMapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/expenses.json");

        expenses = objectMapper.readValue(is,
                new TypeReference<List<Expense>>() {
        });
    }

    public static List<Expense> getExpenses() {
        return expenses;
    }
}
