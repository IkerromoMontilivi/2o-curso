package org.example

data class Usuari(val id:String)
data class Perfil(val id:String, val info:String)
data class Amic(val nom:String)

val esperaTotal:Long = 8000
val esperaParcial = esperaTotal / 3;