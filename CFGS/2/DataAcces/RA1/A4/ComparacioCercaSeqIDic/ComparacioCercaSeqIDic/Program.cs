namespace ComparacioCercaSeqIDic
{
    using System;
    using System.IO;
    using System.Diagnostics;

    class Program
    {
        static void Main()
        {
            string fIter = "iteracions.csv";
            string fTemps = "temps.csv";

            File.WriteAllText(fIter, "Mida;Cerca seqüencial;Cerca Dicotomica\n");
            File.WriteAllText(fTemps, "Mida;Cerca seqüencial;Cerca Dicotomica\n");

            Random rnd = new Random();

            Console.WriteLine("Començant comparacions");
            int n = 1;
            for (int mida = 1000; mida <= 100000; mida += 500)
            {
                int[] arrayDades = new int[mida];
                for (int i = 0; i < mida; i++)
                {
                    arrayDades[i] = (i + 1) * 2;
                }

                int numCerques = mida / 4;
                double sumaIterSeq = 0, sumaTempsSeq = 0;
                double sumaIterDic = 0, sumaTempsDic = 0;

                for (int j = 0; j < numCerques; j++)
                {
                    int valorACercar = rnd.Next(1, (mida * 2) + 1);

                    ResultatsCerca resSeq = CercaSeq(arrayDades, valorACercar);
                    sumaIterSeq += resSeq.iteracionsActual;
                    sumaTempsSeq += resSeq.tempsActual;

                    ResultatsCerca resDic = CercaDic(arrayDades, valorACercar);
                    sumaIterDic += resDic.iteracionsActual;
                    sumaTempsDic += resDic.tempsActual;
                }

                DadesAlgorisme dSeq = new DadesAlgorisme("CercaSeq", mida, sumaIterSeq / numCerques, sumaTempsSeq / numCerques);
                DadesAlgorisme dDic = new DadesAlgorisme("CercaDic", mida, sumaIterDic / numCerques, sumaTempsDic / numCerques);

                DadesAlgorisme.GuardarComparacio(dSeq, dDic, fIter, fTemps);
                Console.WriteLine($"Acabao {n++}");
            }
            Console.WriteLine("Comparacions acabades");
        }

        static ResultatsCerca CercaSeq(int[] array, int valor)
        {
            Stopwatch sw = Stopwatch.StartNew();
            bool trobat = false;
            int m = 0, comparacions = 0;

            while (m < array.Length && !trobat && array[m] <= valor)
            {
                comparacions++;
                if (array[m] == valor) trobat = true;
                m += 1;
            }

            sw.Stop();
            return new ResultatsCerca(comparacions, sw.ElapsedTicks);
        }

        static ResultatsCerca CercaDic(int[] array, int valor)
        {
            Stopwatch sw = Stopwatch.StartNew();
            int lower = 0;
            int upper = array.Length - 1;
            int comparacions = 0;
            bool acabar = false, trobat = false;

            while (!acabar)
            {
                if (lower > upper)
                    acabar = true;

                int n = (upper - lower) / 2 + lower;
                comparacions++;

                if (valor < array[n])
                    upper = n - 1;
                else if (valor > array[n])
                    lower = n + 1;
                else { 
                    trobat = true;
                    acabar = true;
                }

                if (lower > upper && !trobat)
                    acabar = true;
            }

            sw.Stop();
            return new ResultatsCerca(comparacions, sw.ElapsedTicks);
        }
    }
}
