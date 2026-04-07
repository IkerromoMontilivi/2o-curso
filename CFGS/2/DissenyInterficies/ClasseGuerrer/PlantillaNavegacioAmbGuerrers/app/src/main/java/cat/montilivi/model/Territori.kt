package cat.montilivi.model

data class Territori(
    val id:String,
    val nom:String,
    val ubicacioGeografica:String,
    val grandariaKm2:Double,
    val tipus: TipusTerritori,
    val recursosNaturals:List<String>,
    val clans:MutableList<String>,
    val clima: Clima,
    val poblacio:Int,
    val historia:String,
    val foto: String
){
    enum class TipusTerritori {
        MUNTANYA, PLA, COSTA, DESERT, SELVA, GLACIAR;
    }

    enum class Clima {
        TEMPLAT, CONTINENTAL, MEDITERRANI, POLAR, TROPICAL, DESERTIC, MUNTANYOS
    }
}