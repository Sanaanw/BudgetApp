import java.time.LocalDate

class Income(
    amount: Float,
    date: LocalDate,
    description: String,
    category: String,
    var sourceOfIncome: String
) : Transaction(amount, date, description, category) {

    override fun display() {
        println("Income: $amount | $category | $sourceOfIncome")
    }
}