package org.example

import io.github.aakira.napier.Napier
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.withPermit
import org.example.Model.Comanda
import org.example.Model.Ingredient
import org.example.Model.Plat
import org.example.Traca.TracaIngredient
import org.example.Traca.TracaPlat
import kotlin.random.Random

object ServeiCuina {

    val probCremat = 0.15
    val probCaigut = 0.05
    val maxReintents = 3
    val tagServei = "ServeiCuina"
    suspend fun cuinaIngredient(ing: Ingredient): TracaIngredient {
        val cuiner = GestorDeRecursos.canalCuiners.receive()
        val ti = System.currentTimeMillis()
        val semaforRecurs = GestorDeRecursos.getEinaSemafor(ing.recursNecessari)
        val nomFil = Thread.currentThread().name

        try{
        semaforRecurs.withPermit {
            Napier.i("[${cuiner.nom}] COMENÇA a cuinar ${ing.nom} amb ${ing.recursNecessari}", tag = tagServei)
            delay(ing.tempsCoccio)

            if (Random.nextDouble() < probCremat) {
                throw IngredientCrematException(ing.nom, cuiner.nom)
            }
        }

        val tf = System.currentTimeMillis()
        return TracaIngredient(ing.nom, ing.recursNecessari, tf - ti, cuiner.nom)
        }
        finally {
            GestorDeRecursos.canalCuiners.send(cuiner)
        }
    }

    suspend fun preparaPlat(plat: Plat, comandaId: Int, cuinerId: Int): TracaPlat {
        val cuiner = GestorDeRecursos.canalCuiners.receive()
        val tiPlat = System.currentTimeMillis()
        try {


            val ingredientsCuinats = coroutineScope {
                plat.ingredients.map { ingredient ->
                    async {
                        var intents = 0
                        var resultat: TracaIngredient? = null
                        while (resultat == null) {
                            try {
                                intents++
                                resultat = cuinaIngredient(ingredient)
                            } catch (e: IngredientCrematException) {
                                if (intents >= maxReintents) throw e
                            }
                        }
                        resultat!!
                    }
                }.awaitAll()
            }

            if (Random.nextDouble() < probCaigut) {
                throw PlatCaigutException(plat.nom, cuiner.nom)
            }

            delay(plat.tempsEmplatat)
            return TracaPlat(plat.nom, System.currentTimeMillis() - tiPlat, ingredientsCuinats, comandaId, cuiner.nom)
        }
            finally {
            GestorDeRecursos.canalCuiners.send(cuiner)
        }
    }

    suspend fun gestionaComanda(comanda: Comanda) {
        coroutineScope {
            comanda.plats.forEach { plat ->
                launch {
                        val traca = preparaPlat(plat, comanda.id, 1)
                        MagatzemResultats.afegeixPlatAcabat(traca)

                }
            }
        }
    }
}