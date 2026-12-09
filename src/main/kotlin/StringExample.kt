package org.example

fun main(){

    val name: String = "Atogmatoma"
    val age: Int = 31

    // Concatenar Strings

    //Version simple: print("Me llamo " + name + " y tengo " + age + " años")
    //Versión chula
    println("Me llamo $name y tengo $age años")

    val price: Double = 20.0
    val quantity: Int = 3

    //Operaciones dentro de strings
    println("El precio total es ${price * quantity} euros")


    println("Es mayor de edad? ${age >= 18}")

    //Salto de linea en un string
    println("Esto es un \n ejemplo")

    //Tabular
    println("Esto es un \t ejemplo")

    //Meter cosas entre comillas
    println("Esto es un \"ejemplo\"")

    //Casteo: convertir de un tipo de variable a otra
    val example: String = "3"
    val example2: Int = 4

    val result = example2 + example.toInt()
    //Varias transformaciones: toString, toDouble, toFloat
    println("Resultado de la suma es : $result")



}