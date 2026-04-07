package model

data class Planeta(
    val id: String,
    val nom: String,
    val sistemaAlQuePertany: String,
    val massa : Exponent,
    val radiKm : Int,
    val temperaturaMitjanaSuperficieCelsius : Double,
    val tipusTemperatura : TempPlaneta,
    val composicioAtmosfera : List<Atoms>,
    val descubridors : List<String>,
    val conteAigua: Boolean,
    val coloniesHumanes : Boolean,
    val acceleracioGravetatSuperficieMetresPerSegonQuadrat: Double,
    val foto : String,
    val color : ColorDescomposat,
    val continents : List<String>
){

    override fun toString(): String {
        return "       Planeta: ${nom}:\n" +
                "       id = ${id}\n" +
                "       sistemaAlQuePertany = ${sistemaAlQuePertany}\n" +
                "       massa = ${massa}\n" +
                "       radiKm = ${radiKm}\n" +
                "       temperaturaMitjanaSuperficieCelsius = ${String.format("%.2f", temperaturaMitjanaSuperficieCelsius)}\n" +
                "       tipusTemperatura = ${tipusTemperatura}\n" +
                "       composicioAtmosfera = ${composicioAtmosfera.joinToString(", ")}\n" +
                "       descubridors = ${descubridors.joinToString(", ")}\n" +
                "       conteAigua = ${conteAigua}\n" +
                "       acceleracioGravetatSuperficieMetresPerSegonQuadrat = ${String.format("%.2f", acceleracioGravetatSuperficieMetresPerSegonQuadrat)}\n" +
                "       foto = ${foto}\n" +
                "       color = ${color}\n" +
                "       continents:\n${continents.joinToString("\n")}\n"
    }

    enum class TempPlaneta{
        Gelat,
        Templat,
        Calent
    }

    enum class Atoms{
        Hidrogen,
        Heli,
        Oxigen,
        Carboni,
        Nitrogen,
        Altres
    }

}

