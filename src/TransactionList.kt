class TransactionList {

    private val transactionList = mutableListOf<Transaction>()

    fun addTransaction(transaction: Transaction) {
        transactionList.add(transaction)
    }

    fun removeTransaction(transaction: Transaction) {
        transactionList.remove(transaction)
    }

    fun viewTransactions() {
        transactionList.forEach {
            it.display() // polymorphism
        }
    }
}