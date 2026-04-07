using System;
using System.IO;

namespace ComparacioOrdenacions
{
    class Program
    {
        static void Main()
        {
            string[] fitxers = { "ordenada.csv", "inversa.csv", "aleatoria.csv" };
            foreach (var f in fitxers)
                File.WriteAllText(f, "Mida;SeleccioDirecta;Sacsejada;QuickSort\n");

            Random rnd = new Random();

            for (int mida = 100; mida <= 10000; mida += 100)
            {
                int[] ordenada = GenerarDades(mida, "ordenada", rnd);
                int[] inversa = GenerarDades(mida, "inversa", rnd);
                int[] aleatoria = GenerarDades(mida, "aleatoria", rnd);

                ProcessarIGuardar("ordenada.csv", ordenada);
                ProcessarIGuardar("inversa.csv", inversa);
                ProcessarIGuardar("aleatoria.csv", aleatoria);

                Console.WriteLine($"Processada mida: {mida}");
            }
        }

        static int[] GenerarDades(int mida, string tipus, Random rnd)
        {
            int[] t = new int[mida];
            for (int i = 0; i < mida; i++)
            {
                t[i] = i;
            }

            if (tipus == "inversa")
            {
                Array.Reverse(t);
            }
            else if (tipus == "aleatoria")
            {
                for (int i = 0; i < mida; i++)
                {
                    int j = rnd.Next(i, mida);
                    int temp = t[i];
                    t[i] = t[j];
                    t[j] = temp;
                }
            }
            return t;
        }

        static void ProcessarIGuardar(string fitxer, int[] dades)
        {
            int[] t1 = (int[])dades.Clone();
            int[] t2 = (int[])dades.Clone();
            int[] t3 = (int[])dades.Clone();

            long cSeleccio = SeleccioDirecta(t1);
            long cSacsejada = Sacsejada(t2);
            long cQuick = OrdenaQuickSort(t3, 0, t3.Length - 1, 0);

            DadesAlgorisme.GuardarResultats(fitxer, dades.Length, cSeleccio, cSacsejada, cQuick);
        }

        static long SeleccioDirecta(int[] t)
        {
            long nComp = 0;
            for (int i = 0; i < t.Length - 1; i++)
            {
                int min = i;
                for (int j = i + 1; j < t.Length; j++)
                {
                    nComp++;
                    if (t[j] < t[min]) min = j;
                }
                int aux = t[i];
                t[i] = t[min];
                t[min] = aux;
            }
            return nComp;
        }

        static long Sacsejada(int[] t)
        {
            long nComp = 0;
            int esq = 0, dre = t.Length - 1, ultim = t.Length - 1;
            while (esq < dre)
            {
                for (int i = esq; i < dre; i++)
                {
                    nComp++;
                    if (t[i] > t[i + 1])
                    {
                        int aux = t[i];
                        t[i] = t[i + 1];
                        t[i + 1] = aux;
                        ultim = i;
                    }
                }
                dre = ultim;
                for (int i = dre; i > esq; i--)
                {
                    nComp++;
                    if (t[i] < t[i - 1])
                    {
                        int aux = t[i];
                        t[i] = t[i - 1];
                        t[i - 1] = aux;
                        ultim = i;
                    }
                }
                esq = ultim;
            }
            return nComp;
        }

        static long OrdenaQuickSort(int[] t, int li, int ls, long nComp)
        {
            if (li < ls)
            {
                int mig = (li + ls) / 2;
                int pivot = t[mig];
                int i = li;
                int j = ls;
                do
                {
                    while (t[i] < pivot) { i++; nComp++; }
                    while (t[j] > pivot) { j--; nComp++; }

                    if (i <= j)
                    {
                        int aux = t[i];
                        t[i] = t[j];
                        t[j] = aux;
                        i++;
                        j--;
                    }
                    nComp++;
                } while (i <= j);

                if (li < j) nComp = OrdenaQuickSort(t, li, j, nComp);
                if (i < ls) nComp = OrdenaQuickSort(t, i, ls, nComp);
            }
            return nComp;
        }
    }
}