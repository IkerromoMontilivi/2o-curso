using System.IO;

public class DadesAlgorisme
{
    public string nomAlgorisme;
    public int midaDades;
    public long comparacions;

    public DadesAlgorisme(string nom, int mida, long comps)
    {
        nomAlgorisme = nom;
        midaDades = mida;
        comparacions = comps;
    }

    public static void GuardarResultats(string fitxer, int mida, long cSeleccio, long cSacsejada, long cQuick)
    {
        using (StreamWriter sw = new StreamWriter(fitxer, true))
        {
            sw.WriteLine($"{mida};{cSeleccio};{cSacsejada};{cQuick}");
        }
    }
}