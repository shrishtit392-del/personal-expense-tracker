package Expense.Tracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DashboardController {

    private final ExpenseService expenseService;

    public DashboardController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute("expenses", expenseService.getAllExpenses());

        model.addAttribute("totalExpenses", expenseService.getTotalExpenses());

        double monthlyBudget = 20000;

        model.addAttribute("monthlyBudget", monthlyBudget);

        model.addAttribute(
        "remainingBudget",
        monthlyBudget - expenseService.getTotalExpenses()
        );

        return "index";
    }

    @PostMapping("/expenses")
    public String addExpense(
            @RequestParam String name,
            @RequestParam double amount,
            @RequestParam String category,
            RedirectAttributes redirectAttributes) {

        expenseService.addExpense(name, amount, category);

        redirectAttributes.addFlashAttribute(
                "message", "Expense added successfully!");

        return "redirect:/";
    }
    @PostMapping("/expenses/delete/{id}")
    public String deleteExpense(@PathVariable int id) {

        expenseService.deleteExpense(id);

        return "redirect:/";
    }
    

    @GetMapping("/expenses/edit/{id}")
    public String editExpense(@PathVariable int id, Model model) {

    Expense expense = expenseService.getExpenseById(id);

    if (expense == null) {
        return "redirect:/";
    }

    model.addAttribute("expense", expense);

    return "edit-expense";
    }

    @PostMapping("/expenses/update/{id}")
    public String updateExpense(
        @PathVariable int id,
        @RequestParam String name,
        @RequestParam double amount,
        @RequestParam String category) {

    expenseService.updateExpense(id, name, amount, category);

    return "redirect:/";
    }

}
