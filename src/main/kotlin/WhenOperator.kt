 package org.example

fun main(){

    //Operador When: versión pontente del ifelse

    val userRole:String = "admin"

    //if version

    val permission = if(userRole == "admin"){
        "full access"
    } else if(userRole == "editor"){
        "Editing access"
    } else if(userRole == "viewer"){
        "Viewer access"
    } else {
        "Unknown rol"
    }

    //When version

    val permission2 = when(userRole){
        "admin" -> "Full access"
        //"editor" -> "Editing access"
        "editor" -> {
            print("Hola editor")
            print("Hola editor")
        }
        "viewer", "guest" -> "Viewer access"
        else -> "Unknown rol"
    }

    //Vale también con cualquier tipo de variable

    val score = 67
    val example = when{
        score > 50 -> "Aprobado"
        score > 70 && permission2 == "Full access" -> "pepe"
        else -> "Unknown role"
    }

    //Para pocas opciones: usar el if, para muchas: usar el when

    //Rangos

    // Convertir esto una versión más cómoda
    // usando los rangos
    val level = 8
    when{
        level > 0 && level <= 3 -> print("Noob")
        level > 3 && level <= 5 -> print("Beginner")
        level > 6 && level <= 8 -> print("Intermediate")
        level > 8 -> print("Bombita")
        else -> ""
    }

    val myRange:IntRange = 0..10

    when(level){
        !in -100..0 -> print("")
        in 0..3 -> print("Noob")
        in 4..5 -> print("Beginner")
        in 6..8 -> print("Intermediate")
        in 9..10 -> print("Bombita")
        else -> ""
    }

}