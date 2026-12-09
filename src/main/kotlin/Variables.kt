package org.example

fun main() {

    // VARIABLES

    // val: palabra clave reservada por el sistema
    // para crear valores FIJOS. No se pueden crear
    // "values" con el mismo nombre

    val name = "Atogmatoma"

    // var: palabra clave reservada por el sistema
    // para crear valores VARIABLES.

    var age = 31

    println(name)
    println(age)

    age = 34

    println(age)

    // Tipos de variables
    // Numericas
    var score = 1 //int, declaracion implicita
    var score2:Int = 1 // int, declaracion explicita
    var score3:Long = 123874918749127934 //int pero aumentando la memoria de ram para guardar la variable
    var score4:Float = 4.8F //Float, decimales sencillos, poca precision
    var score5:Double = 5.78946 //Double, decimales con mas precision

    // Alfanumericas

    var example:String = "asdlfkjasf5220248**@@@&&&"//String, entre comillas, puedes poner de all
    var miniExample:Char = 'A' //Char, un solo caracter, comillas simples, puedes meter lo que quieras

    // Booleanas
    var isPremium2:Boolean = true //Booleano, soport solo "true" o "false"

    // OPERACIONES

    // Operaciones aritmeticas
    val firstNumber:Int = 2
    val secondNumber:Int = 8

    println("Sumar: ")
    // println(firstNumber + secondNumber)
    val result = firstNumber + secondNumber
    println(result)


    println("Restar: ")
    println(firstNumber - secondNumber)

    println("Multiplicar")
    println(firstNumber * secondNumber)

    println("Dividir: ")
    println(firstNumber / secondNumber)

    println("Resto(modulo): ")
    println(firstNumber % secondNumber)

    // Operadores de comparacion

    /*
    *
    * == (igual a)
    * != (distinto)
    * > (mayor que)
    * < (menor que)
    * >= (mayor o igual que)
    * <= (menor o igual que)
    *
    * */

    //Ejemplos

    val edad: Int = 30
    val isThirty: Boolean = edad == 30
    val isNotThirty: Boolean = edad != 37
    val isAdult:Boolean = edad >= 18
    println(isAdult)

    // Operadores logicos

    /*
    * && (and, ambas opciones true)
    * || (or, al menos una condicion verdadera)
    * ! (opposite, invertir el valor)
    * */

    // Ejemplos

    val age2: Int = 25
    val hasTicket: Boolean = true

    val canAccess: Boolean = age2 >= 18 && hasTicket
    println("Puede acceder age2: " + canAccess)

    val isPremium: Boolean = false
    val hasFreeTrial: Boolean = true
    val canEnter = isPremium || hasFreeTrial
    println("Puede entrar el freeTrial: " + canEnter)

    val isBlocked: Boolean = false
    val isNotBlocked :Boolean = !isBlocked



}