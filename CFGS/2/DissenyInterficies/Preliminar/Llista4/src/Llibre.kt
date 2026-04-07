class LlibreBNE(
    val idBNE: String = "",
    val autorPersones: List<String> = listOf(),
    val autorEntitats: List<String> = listOf(),
    val titol: String = "",
    val descripcio: String = "",
    val genere: String = "",
    val dipositLegal: String = "",
    val pais: String = "",
    val idioma: String = "",
    val versioDigital: String = "",
    val textOCR: String = "",
    val isbn: String = "",
    val tema: String = "",
    val editorial: String = "",
    val llocPublicacio: String = ""){

    fun llibreALinea(): String {
        var string = idBNE +";"
        autorPersones.forEach{persones ->
            string += "$persones //"
        }
        string += ";"
        autorEntitats.forEach{ entitats ->
            string += "$entitats //"
        }
        string += ";"
        string += titol +";"
        string += descripcio +";"
        string += genere +";"
        string += dipositLegal +";"
        string += pais +";"
        string += idioma +";"
        string += versioDigital +";"
        string += textOCR +";"
        string += isbn +";"
        string += tema +";"
        string += editorial +";"
        string += llocPublicacio
        return string
    }
}