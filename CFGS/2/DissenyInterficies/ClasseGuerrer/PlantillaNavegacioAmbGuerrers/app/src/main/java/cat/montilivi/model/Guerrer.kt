package cat.montilivi.model

data class Guerrer (
    val id:String,
    val nom:String,
    val teAlias: Boolean,
    val alias: String,
    val idClan:String,
    val foto: String,
    val color: ColorDescomposat,
    val motivacio:String = "",
    val historia: String,
    val enMissio: Boolean,
    val forsa: Int,
    val resistencia: Int,
    val atac: Int,
    val defensa: Int,
    val vida:Int,
    val agilitat: Int,
    val experiencia: Int,
    val reputacio:Int,
    val habilitatsEspecials:List<Habilitat> = emptyList(),
    val equipament:List<Equipament> = emptyList(),
    val rangMilitar: Rang = Rang.NOVELL,
    val debilitats:List<String> = emptyList(),
    val historialBatalles:List<String> = emptyList(),
)
{
    enum class Rang {
        NOVELL, SOLDAT, VETERA, OFICIAL, CAP, GENERAL, LLEGENDA
    }

    enum class Equipament {
        ESPASA, DESTRAL, LLANSA, ARC, ARMADURA, ESCUT, CASC, CAVALL, POCIO_CURACIO, DAGA, MARTELL, FONDA; }


    enum class Habilitat {
        COMBAT, ESTRATEGIA, VIGILANCIA, ESPIONATGE, EXPLORACIO,  MAGIA, CURACIO, SIGIL;
    }
}





