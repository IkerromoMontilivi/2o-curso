import java.util.Dictionary
import java.util.Scanner
import java.util.Vector
import kotlin.coroutines.suspendCoroutine
import kotlin.math.sqrt

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   ex16()
}

fun mostrarMatriu(matriu : MutableList<MutableList<Int>>){
    for(i in 0..<matriu.count()){
        for(j in 0..<matriu[i].count()){
         print("${matriu[i][j]} ")
        }
        println()
    }
}

fun mostrarLlista(llista : MutableList<Int>){
    for(i in 0..<llista.count()){
        print("${llista[i]} ")
    }
}

fun ex2(){
    val linea = Scanner(System.`in`)
    println("Escriu les dimensions N i M")
    var N = linea.nextInt()
    var M = linea.nextInt()
    val matriu : MutableList<MutableList<Int>> = mutableListOf()
    for(i in 1..M){
        val fila : MutableList<Int> = mutableListOf()
        for(j in 1..N){
            fila.add(i)
        }
        matriu.add(fila)
    }
    mostrarMatriu(matriu)
}

fun ex3(){
    val linea = Scanner(System.`in`)
    println("Escriu les dimensions N i M")
    var N = linea.nextInt()
    var M = linea.nextInt()
    val matriu : MutableList<MutableList<Int>> = mutableListOf()
    for(i in 1..M){
        val fila : MutableList<Int> = mutableListOf()
        for(j in 1..N){
            fila.add(j)
        }
        matriu.add(fila)
    }
    mostrarMatriu(matriu)
}

fun ex4(){
    val linea = Scanner(System.`in`)
    println("Escriu les dimensions N i M")
    var N = linea.nextInt()
    var M = linea.nextInt()
    val matriu : MutableList<MutableList<Int>> = mutableListOf()
    var cont = 1
    for(i in 1..M){
        val fila : MutableList<Int> = mutableListOf()
        for(j in 1..N){
            fila.add(cont)
            cont++
        }
        matriu.add(fila)
    }
    mostrarMatriu(matriu)
}

fun ex5(){
    val linea = Scanner(System.`in`)
    println("Escriu les dimensions N i M")
    var N = linea.nextInt()
    var M = linea.nextInt()
    val matriu : MutableList<MutableList<Int>> = mutableListOf()
    var cont = N*M
    for(i in 1..M){
        val fila : MutableList<Int> = mutableListOf()
        for(j in 1..N){
            fila.add(cont)
            cont--
        }
        matriu.add(fila)
    }
    mostrarMatriu(matriu)
}

fun ex6(){
    val linea = Scanner(System.`in`)
    println("Escriu les dimensions N")
    var N = linea.nextInt()
    val matriu : MutableList<MutableList<Int>> = mutableListOf()
    for(i in 1..N){
        val fila : MutableList<Int> = mutableListOf()
        for(j in 1..N){
            if(i == j)
                fila.add(1)
            else
                fila.add(0)

        }
        matriu.add(fila)
    }
    mostrarMatriu(matriu)
}

fun ex7(){
    val linea = Scanner(System.`in`)
    println("Escriu les dimensions N del vector")
    var N = linea.nextInt()
    val vector : MutableList<Int> = mutableListOf()
    for(i in 1..N){
        println("Escriu el numero de la poscio $i")
        vector.add(linea.nextInt())
    }
    mostrarLlista(vector)
}

fun minVector(vector : MutableList<Int>): String{
    var mesPetit = vector[0]
    var cont = 0
    var pos = 0
    for(numero in vector){
        if(numero < mesPetit) {
            mesPetit = numero
            pos = cont
        }
        cont++
    }
    return "$mesPetit;$pos"
}

fun minMatriz(matriz : MutableList<MutableList<Int>>): String{
    var mesPetit = matriz[0][0]
    var x = 0
    var y = 0
    for(i in 0..<matriz.count()){
        for(j in 0..<matriz[i].count()){
            if(matriz[i][j] < mesPetit){
                mesPetit = matriz[i][j]
                x = i
                y = j
            }
        }
    }
    return "$mesPetit;$x;$y"
}

fun maxMatriz(matriz : MutableList<MutableList<Int>>): String{
    var mesPetit = matriz[0][0]
    var x = 0
    var y = 0
    for(i in 0..<matriz.count()){
        for(j in 0..<matriz[i].count()){
            if(matriz[i][j] > mesPetit){
                mesPetit = matriz[i][j]
                x = i
                y = j
            }
        }
    }
    return "$mesPetit;$x;$y"
}

fun avgMatriz(matriz : MutableList<MutableList<Int>>) : Double {
    var sum = 0
    var cont = 0
    for (i in 0..matriz.count()){
        for (j in 0..<matriz[i].count()) {
            cont++
            sum += matriz[i][j]
        }
    }
    return sum.toDouble()/cont
}

fun revesVector(vector : MutableList<Int>) : MutableList<Int>{
    var vectorReves : MutableList<Int> = mutableListOf()
    for(i in (vector.count()-1) downTo 0){
        vectorReves.add(vector[i])
    }
    return vectorReves
}

fun comprobarRepes(matriz1 : MutableList<MutableList<Int>>, matriz2 : MutableList<MutableList<Int>>) : List<Int>{
    var numsMatriz1 : MutableSet<Int> = mutableSetOf()
    var llistaRepes : MutableList<Int> = mutableListOf()
    for(i in 0..<matriz1.count()){
        for(j in 0..<matriz1[i].count()){
            numsMatriz1.add(matriz1[i][j])
        }
    }
    for(i in 0..<matriz2.count()){
        for(j in 0..<matriz2[i].count()){
            if(!numsMatriz1.add(matriz2[i][j]))
                llistaRepes.add(matriz2[i][j])
        }
    }



    return llistaRepes
}

fun comprovarNoRepes(matriz1 : MutableList<MutableList<Int>>, matriz2 : MutableList<MutableList<Int>>) : Set<Int>{
    var numsNoRepes : MutableSet<Int> = mutableSetOf()
    for(i in 0..<matriz1.count()){
        for(j in 0..<matriz1[i].count()){
            numsNoRepes.add(matriz1[i][j])
        }
    }
    for(i in 0..<matriz2.count()){
        for(j in 0..<matriz2[i].count()){
            if(!numsNoRepes.add(matriz2[i][j]))
                numsNoRepes.remove(matriz2[i][j])
        }
    }

    return numsNoRepes
}

fun ex14(vector1 : MutableList<Int>, vector2: MutableList<Int>) : MutableList<Int>{
    var llista : MutableList<Int> = mutableListOf()
    var i = 0
    var j = 0
    while(i <vector1.count() && j<vector2.count()){
        if(vector1[i] < vector2[j]){
            llista.add(vector1[i])
            i++
        }
        else if(vector2[j] < vector1[i]){
            llista.add(vector2[j])
            j++
        }
        else{
            llista.add(vector1[i])
            i++
            j++
        }
    }
    while(i < vector1.count()){
        llista.add(vector1[i])
        i++
    }
    while(j < vector2.count()){
        llista.add(vector2[j])
        j++
    }
    return llista
}

fun ex15(){
    val linea = Scanner(System.`in`)
    val reis : MutableMap<String,Int> = mutableMapOf()
    println("Escriu el nom del rei (exit per sortir)")
    var paraula = linea.next().lowercase()
    var nom = paraula.substring(0, 1).uppercase() + paraula.substring(1)
    while(nom != "Exit"){
        if(reis.contains(nom))
            reis[nom] = reis[nom]!! + 1
        else
            reis[nom] = 1

        println("Escriu el nom del rei (exit per sortir)")
        paraula = linea.next().lowercase()
        nom = paraula.substring(0, 1).uppercase() + paraula.substring(1)
    }
}

fun ex16(){
    val linea = Scanner(System.`in`)
    println("Numero de pisos:")
    var nPisos = linea.nextInt()
    println("Numero de portes per pis:")
    var nPortes = linea.nextInt()
    println("Cadena representat la vivenda de cada assistent:")
    var pisos = mutableMapOf<Int, String>()
    while(linea.hasNextInt()){
        var pis = linea.nextInt()
        if (linea.hasNext()) {
            var lletra = linea.next()
            pisos[pis] = lletra
        }
    }
    if(pisos.count() >= nPisos*nPortes/2)
        println("Hi han ${pisos.count()} vivendes representades de ${nPisos*nPortes}\nPot començar la reunio")

    else
        println("Hi han ${pisos.count()} vivendes representades de ${nPisos*nPortes}\nNo pot començar la reunio")

}

