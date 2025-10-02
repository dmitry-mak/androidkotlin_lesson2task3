package ru.netology

fun main() {

    val purchaseAmount = 15_000

    val isRegularCustomer = true

    var finalAmount: Double = purchaseAmount.toDouble();

    if (purchaseAmount > 10_000) {
        finalAmount = purchaseAmount * 0.95
    } else if (purchaseAmount > 1_000 && purchaseAmount <= 10_000) {
        finalAmount = (purchaseAmount - 100).toDouble()
    } else {
        purchaseAmount
    }

    if (isRegularCustomer) {
        finalAmount = finalAmount * 0.99
    }

    val result = Math.round(finalAmount)
    println(result)
}