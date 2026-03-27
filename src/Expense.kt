import java.time.LocalDate

class Expense(
    amount: Float,
    date: LocalDate,
    description: String,
    category: String,
    var methodOfPayment: String,
    var location: String
) : Transaction(amount, date, description, category) {

    override fun display() {
        println("Expense: $amount | $category | $location | $methodOfPayment")
    }
}