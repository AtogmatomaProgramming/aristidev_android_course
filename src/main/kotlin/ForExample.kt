package org.example

fun main(){

    //Ejemplo for

    // var doubleNumber = 2

//    for (lessonNumber in 1..100){
//        var doubleNumber = 2 * lessonNumber
//        println("Clase número $doubleNumber")
//    }

    // Nota: las variables dentro de un bucle duran una iteración
    // las que crees fueran van a durar toda la ejecución del programa

    // Uso de steps

    val firstLesson = 1
    val secondLesson = 100

    for (lessonNumber in firstLesson..secondLesson step 2){

        println("Clase número $lessonNumber")

    }


}