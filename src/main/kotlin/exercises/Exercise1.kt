package org.example.exercises

/**
 Crea una calculadora que reciba los siguientes
 parámetros.
 -Nombre del producto.
 -Precio por unidad
 -Cantidad
 - % Descuento
 - % Impuestos

 El programa debe calcular (ej: 100):
 -El subtotal (el total previo a impuestos) (100)
 -Cantidad descontada (10)
 -Precio después descuento (90)
 -Cantidad de impuestos (9)
 -Total (ej: 90+9)
 -

  */

fun main(){

    println("Dame nombre producto: ")
    val producto: String = readln()

    println("Dame precio unidad: ")
    val precio: String = readln()

    println("Dame la cantidad: ")
    val cantidad: String = readln()

    println("Dame porcentaje descuento: ")
    val porcentajeDescuento: String = readln()

    println("Dame porcentaje impuestos: ")
    val porcentajeImpuestos: String = readln()

        fun calculadora(precio:String, cantidad:String,
                        porcentajeDescuento:String, porcentajeImpuestos:String): Double {

           val totalPagadoBruto:Double = precio.toDouble() * cantidad.toInt()

           val totalDescontado:Double = totalPagadoBruto*(porcentajeDescuento.toDouble()/100)

           val precioPostDescuento:Double = totalPagadoBruto - totalDescontado

           val impuestosAplicados:Double = precioPostDescuento*(porcentajeImpuestos.toDouble()/100)

           val totalPagado:Double = precioPostDescuento + impuestosAplicados

           return totalPagado

        }

    val totalPagado = calculadora(precio, cantidad, porcentajeDescuento, porcentajeImpuestos)

    val result:String = "Se ha pagado un total de $totalPagado euros \n aplicando un descuento del $porcentajeDescuento % \n" +
            "y añadiendo los impuestos $porcentajeImpuestos % \n al comprar $cantidad unidades, a $precio euros de \n" +
            "de $producto"

    println(result)



}