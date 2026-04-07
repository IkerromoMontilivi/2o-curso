package org.example

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger

val inventariSegur = ConcurrentHashMap<String, Int>();
val inventariInsegur = HashMap<String, Int>();

val vendesExitosesSegures = AtomicInteger(0)
val intentsFallitsSegurs = AtomicInteger(0)
val vendesExitosesInsegures = AtomicInteger(0)
val intentsFallitsInsegurs = AtomicInteger(0)

suspend fun main(){
    inventariSegur["PS5"] = 100;
    inventariInsegur["PS5"] = 100;

    coroutineScope {
        repeat(50){
            idClient ->
            launch{
                intentaCompraSeguraDeProducte("PS5", idClient)
                intentaCompraInseguraDeProducte("PS5", idClient)
            }
        }
    }
    println("-------Informe final-------")
    println("-------Inventari segur-------")
    println("Inventari segur: ${inventariSegur["PS5"]}")
    println("Vendes exitoses segures: ${vendesExitosesSegures}")
    println("Intents fallits segurs: ${intentsFallitsSegurs}")
    println("-------Inventari insegur-------")
    println("Inventari insegur: ${inventariInsegur["PS5"]}")
    println("Vendes exitoses insegures: ${vendesExitosesInsegures}")
    println("Intents fallits insegurs: ${intentsFallitsInsegurs}")
}

private suspend fun intentaCompraSeguraDeProducte(producte: String, idClient: Int) {
    try
    {
        inventariSegur.compute(producte){clau, valor ->
            if(valor == null)
            {
                throw IllegalStateException("Producte desconegut");
            }
            if(valor <= 0)
            {
                throw IllegalStateException("Falla d'estoc");
            }
            valor - 1;
        }
        vendesExitosesSegures.incrementAndGet();
    }
    catch (e: Exception)
    {
        intentsFallitsSegurs.incrementAndGet();
    }
}

private suspend fun intentaCompraInseguraDeProducte(producte: String, idClient: Int) {
    try {
        inventariInsegur.compute(producte) { clau, valor ->
            if (valor == null) {
                throw IllegalStateException("Producte desconegut")
            }
            if (valor <= 0) {
                throw IllegalStateException("Falla d'estoc")
            }
            valor - 1
        }
        vendesExitosesInsegures.incrementAndGet()
    }
    catch (e: Exception){
        intentsFallitsInsegurs.incrementAndGet()
    }
}
