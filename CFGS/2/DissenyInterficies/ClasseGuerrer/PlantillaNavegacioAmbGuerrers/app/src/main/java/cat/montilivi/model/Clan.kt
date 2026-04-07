package cat.montilivi.model

data class Clan (
    val id:String,
    val nom:String,
    val origen:String,
    val idTerritori :String,
    val lema:String,
    val escut:String,
    val anyDeFundacio:Int,
    val historia:String,
    val filosofia: Filosofia,
    val lider:String,
    val membres:List<String>,
    val enemics:MutableList<String>,
    val aliats:MutableList<String>,
    val recursosEconomics:Int,
    val tecnologiesAvancades:Boolean,
    val tradicions:List<Tradicio>,
    val idiomaPrincipal:String,
    val religioPredominant:String,
    val festivitatsImportants:List<String>,
    val relacionsInternacionals:List<String>,
    val reputacioGlobal:Int,
    val influenciaPolitica:Int,
    val capacitatMilitar:Int,
    val nivellTecnologic:Int,
    val estabilitatEconomica:Int,
    val desenvolupamentCultural:Int,
    val benestarGeneral:Int,
    val habilitatDiplomatica:Int,
)
{
    enum class Filosofia {
        HONOR, PODER, SAVIESA, LLEIALTAT, LLIBERTAT, JUSTICIA, VALOR, COMPASSIO
    }

    enum class Tradicio {
        RELIGIOSA, MILITAR, SOCIAL, CULTURAL, FESTIVA
    }
}