import kotlin.random.Random



private val MASCULI = "Masculi"
private val FEMENI = "Femení"

private val Noms = listOf(
    Pair("Tigre", MASCULI),
    Pair("Metralleta", FEMENI),
    Pair("Drac", MASCULI),
    Pair("Espasa", FEMENI),
    Pair("Guerrer", MASCULI),
    Pair("Bandera", FEMENI),
    Pair("Ventall", MASCULI),
    Pair("Joana", FEMENI),
    Pair("Martell", MASCULI),
    Pair("Boira", FEMENI),
    Pair("Xavier", MASCULI),
    Pair("Llum", FEMENI),
    Pair("Foc", MASCULI),
    Pair("Serp", FEMENI),
    Pair("Secret", MASCULI)
)

private val Adjectius = listOf(
    Pair("Rapid", "Rapida"),
    Pair("Fort", "Forta"),
    Pair("Valent", "Valenta"),
    Pair("Astut", "Astuta"),
    Pair("Gros", "Grossa"),
    Pair("Llarg", "Llarga"),
    Pair("Petit", "Petita"),
    Pair("Net", "Neta"),
    Pair("Blanc", "Blanca"),
    Pair("Groc", "Groga"),
    Pair("Boig", "Boja"),
    Pair("Trist", "Trista"),
    Pair("Alt", "Alta"),
    Pair("Curós", "Curosa"),
    Pair("Nou", "Nova")
)

fun CreaGuerrer(num : Int): Guerrer {
    val posNoms = Random.nextInt(0, Noms.size)
    val posAdjectius = Random.nextInt(0, Adjectius.size)
    val nomFinal = Noms[posNoms].first + " " +
            if(Noms[posNoms].second == MASCULI)
                Adjectius[posAdjectius].first
            else
                Adjectius[posAdjectius].second
    return Guerrer(
        id = num,
        nom = nomFinal,
        foto = "",
        color = ColorDescomposat(
            vermell = Random.nextInt(0,256),
            verd = Random.nextInt(0,256),
            blau = Random.nextInt(0,256)
        ),
        edat = Random.nextInt(5,75),
        forca = Random.nextInt(0,101),
        resistencia = Random.nextInt(0,101),
        atac = Random.nextInt(0,101),
        defensa = Random.nextInt(0,101)
    )
}

val dades =
    (1..200).map {
        CreaGuerrer(it)
    }.toMutableList()

fun main() {
    dades.forEach {
        println(it)
    }
}