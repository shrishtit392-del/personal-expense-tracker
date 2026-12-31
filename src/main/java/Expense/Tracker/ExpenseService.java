
package Expense.Tracker;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Add expense
    public void addExpense(String name, double amount, String category) {

        Expense expense = new Expense(
            name,
            amount,
            category,
            LocalDate.now()
        );

        expenseRepository.save(expense);
    }

    // View all expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Delete expense
    public void deleteExpense(int id) {
        expenseRepository.deleteById(id);
    }

    // Find expense by ID
    public Expense getExpenseById(int id) {
        return expenseRepository.findById(id).orElse(null);
    }

    // Update expense
    public void updateExpense(int id, String name,
                              double amount, String category) {

        Expense expense = getExpenseById(id);

        if (expense != null) {
            expense.setName(name);
            expense.setAmount(amount);
            expense.setCategory(category);

            expenseRepository.save(expense);
        }
    }

    // Calculate total expenses
    public double getTotalExpenses() {

        double total = 0;

        for (Expense expense : getAllExpenses()) {
            total += expense.getAmount();
        }

        return total;
    }
}
