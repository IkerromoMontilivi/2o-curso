import java.util.Scanner
import kotlin.math.round
import kotlin.math.PI



fun main() {
    ex13(   )
}

fun ex1(){
    val linea = Scanner(System.`in`)
    println("Escriu 3 numeros:")
    var n1 = linea.nextInt()
    var n2 = linea.nextInt()
    var n3 = linea.nextInt()

    var cont = 0
    var MesGran = n1

    if(MesGran < n2)
        MesGran = n2
    if(MesGran < n3)
        MesGran = n3

    if(MesGran == n1)
        cont++
    if(MesGran == n2)
        cont++
    if (MesGran == n3)
        cont++

    if(cont == 1)
        println("El numero mes gran es $MesGran")
    else
        println("El numero mes gran es $MesGran i hi han $cont repetits")
}

fun ex2(){
    val linea = Scanner(System.`in`)
    println("Escriu 2 numeros:")
    var n1 = linea.nextInt()
    var n2 = linea.nextInt()

    var numero = n1-n2

    if(numero < 0)
        numero = -numero

    println("La diferencia entre $n1 i $n2 es de $numero")
}

fun ex3(){
    val linea = Scanner(System.`in`)
    println("Escriu 2 numeros:")
    var n1 = linea.nextInt()
    var n2 = linea.nextInt()

    if(n1 <= 0 || n2 <= 0)
        println("ERROR")
    else{
        if(n1 % n2 == 0 || n2 % n1 == 0)
            println("Aquests numeros son divisors entre ells")
        else
            println("Aquests numeros no son divisors entre ells")
    }
}

fun ex4(){
    val linea = Scanner(System.`in`)
    println("Escriu un any:")
    var any = linea.nextInt()
    if(any%4 == 0 && any% 100 != 0 || any % 400 == 0)
        println("L'any $any es un any de traspas")
    else
        println("L'any $any no es un any de traspas")
}

fun ex5(){
    val linea = Scanner(System.`in`)
    println("Escriu una quantitat de segons:")
    var segons = linea.nextInt()
    var dies = segons/(24*3600)
    segons = segons%(24*3600)
    var hores = segons/3600
    segons = segons%3600
    var minuts = segons /60
    segons = segons%60

    println("$dies, $hores:$minuts:$segons")
}

fun ex6(){
    val linea = Scanner(System.`in`)
    println("Escriu una expressió horària en el format hores, minuts, segons:")
    var hores = linea.nextInt()
    var minuts = linea.nextInt()
    var segons = linea.nextInt()
    if(hores < 0 || hores > 23 || minuts < 0 || minuts > 59 || segons < 0 || segons > 59){
        println("ERROR")
    }
    else{
        var segonsTotals = hores * 3600 + minuts * 60 + segons + 1
        hores = segonsTotals/3600
        segonsTotals = segonsTotals%3600
        minuts = segonsTotals /60
        segons = segonsTotals%60

        println("$hores:$minuts:$segons")
    }
}

fun ex7(){
    val linea = Scanner(System.`in`)
    println("Introdueix un import a pagar:")
    var import = linea.nextDouble()
    println("Introdueix la quantitat d'euros amb la que es paga:")
    var efectiu = linea.nextDouble()

    var canvi= ((efectiu - import) * 100).toInt()
    if(canvi < 0)
        println("Error, diners insuficients")
    else{
        println(canvi)
        var monedes2e : Int = canvi/200
        canvi = canvi %200
        var monedes1e = canvi/100
        canvi = canvi % 100
        var monedes50c = canvi/50
        canvi = canvi % 50
        var monedes20c = canvi/20
        canvi = canvi % 20
        var monedes10c = canvi/10
        canvi = canvi % 10
        var monedes5c = canvi/5
        canvi = canvi % 5
        var monedes2c = canvi/2
        canvi = canvi % 1

        println("El canvi sera de\n" +
                "$monedes2e monedes de 2 euros\n" +
                "$monedes1e monedes de 1 euros\n" +
                "$monedes50c monedes de 50 centims\n" +
                "$monedes20c monedes de 20 centims\n" +
                "$monedes10c monedes de 10 centims\n" +
                "$monedes5c monedes de 5 centims\n" +
                "$monedes2c monedes de 2 centims\n" +
                "$canvi monedes de 1 centims")

    }
}

fun ex8(){
    val linea = Scanner(System.`in`)
    println("Escriu 1 numero:")
    var n = linea.nextInt()
    for(i in 0..10){
        var result = n*i
        println("$n x $i = $result")
    }
}

fun ex9(){
    val linea = Scanner(System.`in`)
    println("Escriu el numero de linees desitjat:")
    var nLineas = linea.nextInt()
    var suma = "1 "
    var resultado = 0
    for(i in 1..nLineas){
        if(i != 1)
            suma += "+ $i "
        resultado += i
        println("$suma= $resultado")
    }
}

fun ex10(){
    val linea = Scanner(System.`in`)
    println("Escriu 2 numeros:")
    var a = linea.nextInt()
    var b = linea.nextInt()
    var r = 0
    if(b>a) {
        r = a
        a = b
        b = r
    }

    r = a%b
    while(r != 0){
        a = b
        b = r
        r = a%b
    }
    println("$b")
}

fun ex11(){
    val linea = Scanner(System.`in`)
    println("Escriu el numero de termes que vols mostrar:")
    var termes = linea.nextInt()
    if(termes > 0) {
        var a = 1
        var b = 1
        if (termes == 1)
            println(1)
        else if (termes == 2)
            println("1, 1")
        else {
            var result: Int
            var sequence = "1, 1"
            for (i in 3..termes) {
                result = a + b
                sequence += ", $result"
                a = b
                b = result
            }
            println(sequence)
        }
    }
}

fun ex12(){
    val linea = Scanner(System.`in`)
    println("Escriu un radi:")
    var radi = linea.nextDouble()
    println("Escull una opció")
    println("1 - Calcular la longitud de la circumferència")
    println("2 - Calcular l’àrea del cercle")
    println("3 - Calcular el volum de la esfera")
    var opcio = linea.nextInt()
    if(opcio == 1)
        println(2 * PI *radi)
    else if(opcio == 2)
        println(PI * radi * radi)
    else if(opcio == 3)
        println(3/4.0 * PI * radi * radi * radi)
    else{
        println("ERROR, OPCIO NO VALIDA")
    }
}

fun ex13(){
    val linea = Scanner(System.`in`)
    println("Escriu una lletra:")
    var lletra = linea.next()[0]
    if(lletra.code in 97..122){
        println((lletra.code-32).toChar())
    }
}