package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//Especificamos el contexto
fun main() = runBlocking {
    println("Inicio del programa")
    //la corutina
    launch{
        println("Incio de la descarga")
        //Tiempo que tiene que pasar para mostrar el otro mensaje
        delay(3000)
        println("Descarga finalizada")
    }
    println("El programa sigue ejecutandose")
}