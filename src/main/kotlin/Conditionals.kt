package org.example

fun main() {
    val age = 9
    val isAdult: Boolean = age >= 18

    //Condicional "if"
    if (isAdult) {
        println("Soy mayor de edad")
    } else {
        println("Soy menor de edad")
    }

    //Demostración operador negación !

//    if(!isAdult){
//        println("Soy menor de edad")
//    }

    //Añadir else if()

    val orderTotal: Double = 90.0

    //IMPORTANTE el orden en el que pones lo comandos, ejecución secuencial.
    if (orderTotal >= 100) {
        println("Envío gratis")
    } else if (orderTotal >= 50) {
        println("Envío con descuento")
    } else if (orderTotal >= 25) {
        println("Te regalamos un chupete")
    } else {
        println("Gastos de envío normales")
    }

    //En el ifelse solo puedes enviar un mensaje del bloque,
    //si necesitas enviar los dos mensajes, los bloques if deben
    //estar por separado
    val score = 95

    if (score > 50) {
        println("Aprobado")
    }

    if (score > 90) {
        println("Sobresaliente")
    }

    //Meter varias condiciones con operadores
    //dentro del ifelse

    val price = 75.0
    val isPremiumCostumer: Boolean = true

    if (price >= 100 || isPremiumCostumer) {
        println("Envío gratis")
    }

    //Recuperar valores/resultados que tienes dentro del if

    val myAge = 33
    // val accessMessage = "" (All related con esta variable es la vía lenta y engorrosa

    //Version bruta pero mas optima
    val accessMessage = if (myAge >= 18) {
        // accessMessage = "Mayor de edad"

        //La variable solo almacena la última instrucción,
        //no all lo que está dentro de las llaves.
        println("Pepe")
        "Mayor de edad"
    } else {
        // accessMessage = "Menor de edad"
        "Menor de edad"
    }

    println(accessMessage)

    val score2 = 95

    //Al hacer esto de las variables, para definirla,
    //tiene que tener tanto en sí el if como el else,
    //si no colapsa
    val resultMessage = if(score2 >= 90){
        "Super guay"
        //Puedes almancenar cualquier tipo de variable
    }else if(score2 >= 50){
        //"Regulinchi"
        15
    }else{
        //"Chooos"
        false
    }

}