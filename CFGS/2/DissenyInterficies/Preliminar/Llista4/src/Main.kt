import java.io.File
import java.util.Scanner

fun main() {
    val linea = Scanner(System.`in`)
    val biblioteca = llegeix("src/Llibres.csv")

    var sortir = false
    while(!sortir) {
        println("Menu:")
        println("1. Desa")
        println("2. Donar d'alta un llibre")
        println("3. Eliminar un llibre")
        println("4. Elimina una posicio")
        println("5. Llista de països")
        println("6. Llista del llibres d'un país")
        println("7. Llista d'idiomes")
        println("8. Llista dels llibres d'un idioma")
        println("9. Mostrar informacio d'un llibre per idBNE")
        println("10. Mostrar informacio d'un llibre per posicio")
        println("11. Mostrar informacio dels llibres d'un rang de posicions")
        println("0. Sortir")
        println("\nIntrodueix una opcio:")

        var opcio = linea.nextInt()
        linea.nextLine()

        while (opcio < 0 || opcio > 11) {
            println("Opcio no valida. Introdueix una opcio:")
            opcio = linea.nextInt()
            linea.nextLine()
        }

        if (opcio == 1) {
            desa("src/DesaOutput.csv", biblioteca)
        }
        else if (opcio == 2) {
            altaLlibre(biblioteca, ompleLlibre())
        }
        else if (opcio == 3) {
            println("Introdueix l'idBNE del llibre que vols eliminar:")
            val idBNE = linea.nextLine()
            eliminaLlibre(biblioteca, idBNE)
        }
        else if (opcio == 4) {
            println("Introdueix la posicio del llibre que vols eliminar:")
            val posicio = linea.nextInt()
            linea.nextLine()
            eliminaPosicio(biblioteca, posicio)
        }
        else if (opcio == 5) {
            llistaPaisos(biblioteca)
        }
        else if (opcio == 6) {
            println("Introdueix el país:")
            val pais = linea.nextLine()
            llistaPais(biblioteca, pais)
        }
        else if (opcio == 7) {
            llistaIdiomes(biblioteca)
        }
        else if (opcio == 8) {
            println("Introdueix l'idioma:")
            val idioma = linea.nextLine()
            llistaIdioma(biblioteca, idioma)
        }
        else if (opcio == 9) {
            println("Introdueix l'idBNE del llibre:")
            val idBNE = linea.nextLine()
            llistaLlibre(biblioteca, idBNE)
        }
        else if (opcio == 10) {
            println("Introdueix la posicio del llibre:")
            val posicio = linea.nextInt()
            linea.nextLine()
            llistaPos(biblioteca, posicio)
        }
        else if (opcio == 11) {
            println("Introdueix la posicio inicial:")
            val inici = linea.nextInt()
            linea.nextLine()
            println("Introdueix la posicio de final:")
            val fi = linea.nextInt()
            linea.nextLine()
            llistaRang(biblioteca, inici, fi)
        }

        else if (opcio == 0) {
            sortir = true
            println("Okay, bye!")
        }

        println("Prem enter per continuar...")
        linea.nextLine()
        for(i in 0..30){
            println()
        }
    }


}
fun separa(text : String) : List<String>{
    return text.split("//")
}

fun converteix(linia: String): LlibreBNE {
    val parts = linia.split(";")
    return LlibreBNE(
        idBNE = parts[0],
        autorPersones = separa(parts[1]),
        autorEntitats = separa(parts[2]),
        titol = parts[3],
        descripcio = parts[4],
        genere = parts[5],
        dipositLegal = parts[6],
        pais = parts[7],
        idioma = parts[8],
        versioDigital = parts[9],
        textOCR = parts[10],
        isbn = parts[11],
        tema = parts[12],
        editorial = parts[13],
        llocPublicacio = parts[14]
    )
}

fun llegeix(fitxer : String) : MutableList<LlibreBNE>{
    val Biblioteca : MutableList<LlibreBNE> = mutableListOf()
    val scanner = Scanner(File(fitxer))
    while (scanner.hasNextLine()) {
    Biblioteca.add(converteix(scanner.nextLine()))
    }
    scanner.close()
    return Biblioteca
}

fun desa(fitxer : String, biblioteca : MutableList<LlibreBNE>){
    val fitxerSortida = File(fitxer)
    var llibres : String = ""
    biblioteca.forEach{ llibre ->
        llibres += llibre.llibreALinea() + "\n"
    }
    fitxerSortida.writeText(llibres)
}

fun ompleLlibre() : LlibreBNE{
    val linea = Scanner(System.`in`)
    println("Introdueix l'idBNE:")
    val idBNE = linea.nextLine()
    println("Introdueix els autors (separats per //):")
    val autorPersones = separa(linea.nextLine())
    println("Introdueix les entitats (separats per //):")
    val autorEntitats = separa(linea.nextLine())
    println("Introdueix el titol:")
    val titol = linea.nextLine()
    println("Introdueix la descripcio:")
    val descripcio = linea.nextLine()
    println("Introdueix el genere:")
    val genere = linea.nextLine()
    println("Introdueix el diposit legal:")
    val dipositLegal = linea.nextLine()
    println("Introdueix el pais:")
    val pais = linea.nextLine()
    println("Introdueix l'idioma:")
    val idioma = linea.nextLine()
    println("Introdueix la versio digital:")
    val versioDigital = linea.nextLine()
    println("Introdueix el text OCR:")
    val textOCR = linea.nextLine()
    println("Introdueix l'ISBN:")
    val isbn = linea.nextLine()
    println("Introdueix el tema:")
    val tema = linea.nextLine()
    println("Introdueix l'editorial:")
    val editorial = linea.nextLine()
    println("Introdueix el lloc de publicacio:")
    val llocPublicacio = linea.nextLine()
    val llibre = LlibreBNE(idBNE, autorPersones, autorEntitats, titol, descripcio, genere, dipositLegal, pais, idioma, versioDigital, textOCR, isbn, tema, editorial, llocPublicacio)
    return llibre
}

fun altaLlibre(biblioteca : MutableList<LlibreBNE>, llibre : LlibreBNE){
    var i = 0
    var trobat = false
    while (!trobat && i < biblioteca.size){
        var llibreActual = biblioteca[i]
        if (llibreActual.idBNE == llibre.idBNE){
            trobat = true
            llibreActual = llibre
        }
        i++
    }
    if(!trobat)
        biblioteca.add(llibre)
}

fun eliminaLlibre(biblioteca : MutableList<LlibreBNE>, idBNE : String){
    var i = 0
    var trobat = false
    while (!trobat && i < biblioteca.size){
        var llibreActual = biblioteca[i]
        if (llibreActual.idBNE == idBNE){
            trobat = true
            biblioteca.removeAt(i)
            println("Llibre eliminat")
        }
        i++
    }
    if(!trobat)
        println("Llibre no trobat")

}

fun eliminaPosicio(biblioteca : MutableList<LlibreBNE>, posicio : Int){
    if (posicio >= 0 && posicio < biblioteca.size)
        biblioteca.removeAt(posicio)
}

fun llistaPaisos(biblioteca : MutableList<LlibreBNE>){
    val paisos : MutableSet<String> = mutableSetOf()
    biblioteca.forEach{ llibre ->
        paisos.add(llibre.pais)
    }
    println("Llista de països:")
    paisos.forEach{ pais ->
        println(pais)
    }
}

fun llistaPais(biblioteca : MutableList<LlibreBNE>, pais : String){
    println("Llibres del país $pais:")
    biblioteca.forEach{ llibre ->
        if (llibre.pais == pais)
            println(llibre.titol)
    }
}

fun llistaIdiomes(biblioteca : MutableList<LlibreBNE>){
    val idiomes : MutableSet<String> = mutableSetOf()
    biblioteca.forEach{ llibre ->
        idiomes.add(llibre.idioma)
    }
    println("Llista d'idiomes:")
    idiomes.forEach{ idioma ->
        println(idioma)
    }
}

fun llistaIdioma(biblioteca : MutableList<LlibreBNE>, idioma : String){
    println("Llibres en l'idioma $idioma:")
    biblioteca.forEach{ llibre ->
        if (llibre.idioma == idioma)
            println(llibre.titol)
    }
}

fun llistaLlibre(biblioteca : MutableList<LlibreBNE>, idBNE : String){
    var i = 0

    var trobat = false
    while (!trobat && i < biblioteca.size){
        var llibreActual = biblioteca[i]
        if (llibreActual.idBNE == idBNE){
            trobat = true
            println("Llibre trobat:")
            println(llibreActual.llibreALinea())
        }
        i++
    }
    if(!trobat)
        println("Llibre no trobat")
}

fun llistaPos(biblioteca : MutableList<LlibreBNE>, posicio : Int){
    if (posicio >= 0 && posicio < biblioteca.size) {
        val llibreActual = biblioteca[posicio]
        println("Llibre a la posició $posicio:")
        println(llibreActual.llibreALinea())
    }
    else {
        println("Posició no valida")
    }
}

fun llistaRang(biblioteca : MutableList<LlibreBNE>, inici : Int, fi : Int){
    if (inici >= 0 && fi < biblioteca.size && inici <= fi) {
        println("Llibres de la posició $inici a la $fi:")
        for (i in inici..fi) {
            val llibreActual = biblioteca[i]
            println(llibreActual.llibreALinea())
        }
    }
    else {
        println("Rang no valid")
    }
}
