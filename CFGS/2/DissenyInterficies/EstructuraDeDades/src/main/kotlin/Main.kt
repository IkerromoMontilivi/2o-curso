package org.example

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicInteger


var comptardorNomral : Int = 0
val comptadorAtomic : AtomicInteger = AtomicInteger(0)

suspend fun main(){
    coroutineScope {
        repeat(1000){
            launch{
                comptardorNomral++
                comptadorAtomic.incrementAndGet()
            }
        }
    }
    println("El comptador normal es: $comptardorNomral")
    println("El comptador atomic es: ${comptadorAtomic.get()}")

}
