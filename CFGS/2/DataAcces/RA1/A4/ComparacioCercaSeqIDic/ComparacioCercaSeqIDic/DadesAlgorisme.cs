using System.IO;

public class DadesAlgorisme
{
    public string nomAlgorisme;
    public int midaDades;
    public double promigIteracions;
    public double promigTemps;

    public DadesAlgorisme(string nom, int mida, double pIter, double pTemps)
    {
        nomAlgorisme = nom;
        midaDades = mida;
        promigIteracions = pIter;
        promigTemps = pTemps;
    }

    public static void GuardarComparacio(DadesAlgorisme a1, DadesAlgorisme a2, string fitxerIteracions, string fitxerTemps)
    {
        if (a1.nomAlgorisme == "CercaSeq" && a2.nomAlgorisme == "CercaDic" && a1.midaDades == a2.midaDades)
        {
            using (StreamWriter swI = new StreamWriter(fitxerIteracions, true))
            {
                swI.WriteLine($"{a1.midaDades};{a1.promigIteracions};{a2.promigIteracions}");
            }

            using (StreamWriter swT = new StreamWriter(fitxerTemps, true))
            {
                swT.WriteLine($"{a1.midaDades};{a1.promigTemps};{a2.promigTemps}");
            }
        }
    }
}