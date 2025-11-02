package org.example

// fun calculator to calculate number1 and number2 with specify operator that user enter...
// function get number1 and number2 double type and get oprator that is string type
// after that use when expression conditional to read a lot better
fun calculator(num1: Double, num2: Double, oprator: String): Double {
    return when (oprator) {
        "+"  -> num1 + num2
        "-"  -> num1 - num2
        "*"  -> num1 * num2
        "/"  -> num1 / num2
        "%"  -> num1 % num2
        else -> 0.0
    }
}

//function validateNumbers
fun validateNumbers(number: String): Boolean {
    if (number.contains("+") || number.contains("-") || number.contains("*") || number.contains("/") || number.contains(
            "%"
        )
    ) {
        return false
    }
    return true
}

//function validateOperator
fun validateOperator(operator: String): Boolean {
    return (!operator.contains("+") || !operator.contains("-") || !operator.contains("*") || !operator.contains(
        "/"
    ) || !operator.contains("%"))
}

fun main() {
    //simple calculator
    println("======================simple calculator======================")
    println("       welcome to simple calculator app (console app)        ")
    println("       please enter your number and operator correctly       ")
    println("       ( + , - , * , / , % )")
    println("======================simple calculator======================")

    while (true) {
        println("please enter your number 1 : ")
        val num1 = readlnOrNull() ?: break
        if (!validateNumbers(num1)) break
        println("please enter your number 2 : ")
        val num2 = readlnOrNull() ?: break
        if (!validateNumbers(num2)) break
        println("please enter your operator (+,-,*,/,%) : ")
        val operator = readlnOrNull() ?: break
        if (!validateOperator(operator)) break
        println("your result is ${calculator(num1.toDouble(), num2.toDouble(), operator)}")
    }
}