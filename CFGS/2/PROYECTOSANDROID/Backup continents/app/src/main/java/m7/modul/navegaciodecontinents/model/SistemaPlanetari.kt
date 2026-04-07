package model

data class SistemaPlanetari(
    val id: String,
    val nom: String,
    val planetes: List<String>,
    val foto : String,
    val color : ColorDescomposat,
    val objecteCentral: objecteCentral,
    val radiUnitatsAstronomiques: Double,
    val edatMilionsAnys: Double,
    val numeroPlanetes: Int,

){
    override fun toString(): String {
        return "Sistema Planetari ${nom}:\n" +
                "id = ${id}\n" +
                "Planetes:\n${planetes.joinToString("\n")}" +
                "foto = ${foto}}\n" +
                "color = ${color}\n" +
                "objecteCentral = ${objecteCentral}\n" +
                "radiUnitatsAstronomiques = ${radiUnitatsAstronomiques}\n" +
                "edatMilionsAnys = ${edatMilionsAnys}\n" +
                "numeroPlanetes = ${numeroPlanetes}\n"
    }
}

enum class objecteCentral {
    Estrella,
    ForatNegre
}

