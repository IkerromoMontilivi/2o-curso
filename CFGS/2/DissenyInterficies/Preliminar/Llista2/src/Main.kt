import java.util.Scanner
import kotlin.math.ceil
import kotlin.math.sqrt

fun main() {
    ex9()
}

fun ex1(){
    println("Escriu una frase amb punt final:")
    var lletra = System.`in`.read().toChar()
    var count = 0
    while(lletra != '.'){
        count++
        lletra = System.`in`.read().toChar()
    }
        println("La frase té $count caracters")
}

fun ex2(){
    println("Escriu una frase amb punt final:")
    var lletra = System.`in`.read().toChar()
    var count = 0
    var startCount = false
    var seguir = true
    while(lletra != '.'){
        if(lletra == 'A' || lletra == 'a')
            startCount = true
        if(startCount)
            count++
        lletra = System.`in`.read().toChar()
    }
    if(startCount)
        println("La frase té $count caracters a partir de la primera a/A")
    else
        println("La frase no te la lletra a/A")
}

fun ex3(){
    val linea = Scanner(System.`in`)
    println("Escriu una serie de numeros acabada en 0:")
    var creixent = true
    var numero = linea.next().toInt()
    var lastNumero = numero

    while (numero != 0){
        numero = linea.nextInt()

        println(lastNumero)
        if(numero < lastNumero && numero != 0){
            creixent = false
        }
        lastNumero = numero
    }
    if(creixent)
    println("La serie es creixent")
    else
        println("La serie no es creixent")
}

fun ex4(){
    val linea = Scanner(System.`in`)
    println("Escriu una serie de numeros acabada en 0:")
    var negatiu = true
    var numero = linea.next().toInt()

    while (numero != 0){
        if(numero < 0){
            negatiu = false
        }
        numero = linea.nextInt()
    }
    if(!negatiu)
        println("La serie icloeix numeros negatius")
    else
        println("La serie no incloeix cap numero negatiu")
}

fun ex5(){
    val linea = Scanner(System.`in`)
    println("Escriu una serie de numeros:")
    var ant2= 0
    var ant1= linea.next().toInt()
    var numero = linea.next().toInt()
    var cont = 2
    var suma = numero + ant1

    while(numero <= suma){
        ant2 = ant1
        ant1 = numero
        suma = ant2 + ant1
        numero = linea.next().toInt()
        cont++

    }
    println("S'han introduit $cont numeros i valors dels números que han complert la condició son $ant2, $ant1, $numero")
}

fun ex6(){
    println("Escriu una seqüencia de caracters acabada en punt:")
    var lletra = System.`in`.read().toChar()
    var sequencia = ""
    while(lletra != '.'){
        if(lletra != ' ')
            sequencia += lletra
        lletra = System.`in`.read().toChar()
    }
    println("$sequencia")
}

fun ex7(){
    val linea = Scanner(System.`in`)
    println("Quantitat de numeros a entrar:")
    var N = linea.next().toInt()
    println("Escriu els numeros:")
    var cont3 = 0
    var cont5 = 0
    var numero : Int
    for(i in 1..N){
        numero = linea.next().toInt()
        if(numero%3 == 0 && numero != 0)
            cont3++
        if(numero >= 5)
            cont5++
    }
    println("$cont3 numeros eren múltiples de 3 \n$cont5 numeros eren majors o iguals a 5")
}

fun ex8(){
    val linea = Scanner(System.`in`)
    println("Quantitat de numeros POSITIUS a entrar:")
    var N = linea.next().toInt()
    println("Escriu els numeros:")
    var pos = 1
    var posMesPetit = 1
    var numero : Int
    numero = linea.next().toInt()
    var mesPetit = numero
    for(i in 1..N-1){
        pos++
        numero = linea.next().toInt()
        if(numero < mesPetit){
            mesPetit = numero
            posMesPetit = pos
        }

    }
    println("El numero mes petit es $mesPetit i es troba a la posició $posMesPetit")
}
fun ex9(){
    val linea = Scanner(System.`in`)
    println("Escriu un numero:")
    var numero = linea.next().toDouble()
    var i = 2
    var primer = false
    if(numero >1){
        primer = true
        while(i <= ceil(sqrt(numero)) && primer){
            if(numero.toInt()%i == 0 && numero.toInt() != i)
                primer = false

            i++
        }
    }

    if(primer)
        println("El numero ${numero.toInt()} es primer")
    else
        println("El numero ${numero.toInt()} no es primer")
}