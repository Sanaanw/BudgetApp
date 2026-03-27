import java.time.LocalDate

fun main() {

    val budget = Budget()

    val income1 = Income(
        1000f,
        LocalDate.now(),
        "Salary",
        "Job",
        "Company"
    )

    val expense1 = Expense(
        200f,
        LocalDate.now(),
        "Food",
        "Food",
        "Card",
        "Restaurant"
    )

    budget.addIncome(income1)
    budget.addExpense(expense1)

    budget.viewTransactions()
    budget.viewBudgetSummary()
}