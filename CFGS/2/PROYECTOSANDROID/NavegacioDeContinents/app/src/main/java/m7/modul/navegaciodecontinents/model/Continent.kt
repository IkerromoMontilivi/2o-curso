package model

data class Continent(
    val id: String,
    val nom: String,
    val planeta : String,
    val areaKm2: Double,
    val descripcio : String,
    val historia : String,
    val elevacioMaximaMetres: Int,
    val actividadSimicaFrequent: Boolean,
    val foto : String,
    val color : ColorDescomposat,
    val latitudCentro: Double,
    val longitudCentro: Double,
    val terraFormaDominant: TerraFormaDominant, // EXCLUSIVA
    val recursos: Set<TipusRecurs>,
    val puntsInteres: List<String>
){
    override fun toString(): String {
        return "               Continent ${nom}:\n" +
                "               id = ${id}\n" +
                "               planeta = ${planeta}\n" +
                "               areaKm2 = ${String.format("%.2f", areaKm2)} \n" +
                "               descripcio = ${descripcio}\n" +
                "               historia = ${historia}\n" +
                "               elevacioMaximaMetres = ${elevacioMaximaMetres} metres\n" +
                "               actividadSimicaFrequent = ${actividadSimicaFrequent}\n" +
                "               foto = ${foto}\n" +
                "               color = ${color}\n" +
                "               latitudCentre = ${String.format("%.2f", latitudCentro)}\n" +
                "               longitudCentre = ${String.format("%.2f", longitudCentro)}\n"
                "               terraFormaDominant = ${terraFormaDominant}\\n" +
                "               recursos = ${recursos.joinToString(", ")}\\n" +
                "               puntsInteres = ${puntsInteres.joinToString(", ")}\\n\""
    }

    enum class TerraFormaDominant {
        Plana,
        Altiplà,
        Arxipèlag,
        Conca,
        Serralada
    }

    enum class TipusRecurs {
        Minerals,
        AiguaDolça,
        EnergiaGeotèrmica,
        GasNatural,
        Flora,
        Petroli,
        Radiació
    }


}