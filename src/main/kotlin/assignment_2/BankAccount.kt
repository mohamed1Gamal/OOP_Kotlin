package org.example.assignment_2

class BankAccount{
    val accountID: String
    var balance: Double

    constructor(accountID: String,balance: Double) {
        this.accountID = accountID
        this.balance = balance
    }

    constructor() {
        this.accountID = ""
        this.balance = 0.0
    }


    fun withdraw(amount: Double) {
        if(balance> 0) {
            this.balance-=amount
        } else {
            println("There is no sufficient balance")
        }
    }

    fun deposit(amount: Double) {
        this.balance+= amount
    }


}