import java.time.LocalDate

abstract class Transaction(
    var amount: Float,
    var date: LocalDate,
    var description: String,
    override var category: String
) : Categorizable {

    abstract fun display()
}