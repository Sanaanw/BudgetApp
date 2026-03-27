class Budget {

    private val incomeList = mutableListOf<Income>()
    private val expenseList = mutableListOf<Expense>()

    fun addIncome(income: Income) {
        incomeList.add(income)
    }

    fun addExpense(expense: Expense) {
        expenseList.add(expense)
    }

    fun removeIncome(income: Income) {
        incomeList.remove(income)
    }

    fun removeExpense(expense: Expense) {
        expenseList.remove(expense)
    }

    fun viewTransactions() {
        println("---- INCOME ----")
        incomeList.forEach { it.display() }

        println("---- EXPENSE ----")
        expenseList.forEach { it.display() }
    }

    fun viewBudgetSummary() {
        val totalIncome = incomeList.sumOf { it.amount.toDouble() }
        val totalExpense = expenseList.sumOf { it.amount.toDouble() }

        println("Total Income: $totalIncome")
        println("Total Expense: $totalExpense")
        println("Balance: ${totalIncome - totalExpense}")
    }
}