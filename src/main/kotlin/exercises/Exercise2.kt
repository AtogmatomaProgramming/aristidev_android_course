package org.example.exercises

/*
* Crear un programa que pida al usuario
* un numero del 1 al 12
*
* El programa debe convertir ese número
* en el nombre del mes correspondiente
*
* Ejemplo:
*   -Usuario pone 1, resultado "January"
*   -Usuario pone 2, resultado "February"
*   -Usuario pone número fuera de 1-12, decir invalid month
*
* Usar:
*   -readln()
*   -toInt()
*   -when
*   -else
* */


fun main() {

    var attempsEntry:Int = 3

    while (attempsEntry > 0) {

        println("Dame el número del mes: ")
        val monthNumber: String = readln()
        val monthNumberInteger = monthNumber.toInt()

        if (monthNumberInteger in 1..12) {

            val monthName: String = when(monthNumberInteger) {
                1 -> "January"
                2 -> "February"
                3 -> "March"
                4 -> "April"
                5 -> "May"
                6 -> "June"
                7 -> "July"
                8 -> "August"
                9 -> "September"
                10 -> "October"
                11 -> "November"
                12 -> "December"
                else -> ""
            }

            println("The name for month $monthNumber is $monthName")

            attempsEntry = 0

        } else {
            attempsEntry -= 1
            println("Error al introducir el número de mes")
            println("Te quedan: $attempsEntry intentos")
        }

    }

}