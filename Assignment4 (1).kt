package com.pes.lib

/*

Create class BankAccount
    properties
        - accName - Account Holder Name
        - accNumber - Int - account number - readOnly
        - balance - Int- always initialized to 0

    methods
        - displayInfo() - print all properties
 */

open class BankAccount(
    var accName: String,
    val accNumber: Int
) {
    var balance: Int = 0

    open fun displayInfo() {
        println("Account Holder Name: $accName")
        println("Account Number: $accNumber")
        println("Balance: $balance")
    }
}

/*
create class SavingAccount - inherited from BankAccount

    - additional properties -
        interest rate - Float

      methods:
        credit(amount) - increment balance
        debit(amount) - decrement balance
        override displayInfo - prints interest rate as well
 */

class SavingAccount(
    accName: String,
    accNumber: Int,
    var interestRate: Float
) : BankAccount(accName, accNumber) {

    fun credit(amount: Int) {
        balance += amount
    }

    fun debit(amount: Int) {
        if (amount > balance) {
            println("Insufficient balance to debit $amount")
        } else {
            balance -= amount
        }
    }

    override fun displayInfo() {
        super.displayInfo()
        println("Interest Rate: $interestRate%")
    }
}

fun main() {
    val savings = SavingAccount("John Doe", 100234, 4.5f)
    savings.credit(5000)
    savings.debit(1200)
    savings.displayInfo()
}
