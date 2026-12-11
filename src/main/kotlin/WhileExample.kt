package org.example

fun main(){

    //Ejemplo bucle While: se ejecuta mientras se de una condición
    //Cuidado con bucles infinitos

    var batteryLevel = 100

    while(batteryLevel > 0){
        println("Nivel de batería $batteryLevel")
        batteryLevel -=25
    }

    //Ejemplo "Do While".
    //Este si te ejecuta al menos una vez lo
    //que tiene en su interior
    //independientemente de la condición de su while

    do{

        println("Nivel de batería $batteryLevel")
        batteryLevel -=25

    } while (batteryLevel > 100)


    //Ejemplo del break: romper bloque de código
    //bajo X condición

    var number = 10
    var favNumber = 4

//    while(number > 0){
//        println(number)
//        if (number == favNumber){
//            break
//        }
//        number -= 1
//    }

    //Ejemplo de continue: saltarnos un bucle
    //en lo siguiente, al llegar al 4 se lo salta
    //y no aparece en pantalla

    while(number > 0){

        number -= 1
        if (number == favNumber){
            continue
        }

        println(number)

    }

}