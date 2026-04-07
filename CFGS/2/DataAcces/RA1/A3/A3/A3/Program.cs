using System.Runtime.Intrinsics.X86;
using System.Security.Cryptography;

namespace A3
{
    internal class Program
    {
        static void Main(string[] args)
        {
            StreamReaderEnumerable sr = new StreamReaderEnumerable("DADES.TXT");
            A1(sr);
            B1(sr);
            C1(sr);
            D1(sr);
            E1(sr);
            F1(sr);
            G1(sr);
            H1(sr);
            I1(sr);
            J1(sr);
        }

        /// <summary>
        /// Mostra el nombre total de línies contingudes al fitxer de text.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void A1(StreamReaderEnumerable sr)
        {
            Console.WriteLine($"Conté {sr.Count()} linies");
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra les línies del fitxer que comencen per les lletres "SE".
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void B1(StreamReaderEnumerable sr)
        {
            Console.WriteLine($"Les linies que comencen per SE son:");
            foreach (string nombre in sr.Where(n => n.ToUpper().StartsWith("SE")))
            {
                Console.WriteLine(nombre);
            }
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra les línies del fitxer que contenen les lletres "RA".
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void C1(StreamReaderEnumerable sr)
        {
            Console.WriteLine($"Les linies que contenen RA son:");
            foreach (string nombre in sr.Where(n => n.ToUpper().Contains("RA")))
            {
                Console.WriteLine(nombre);
            }
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra totes les línies del fitxer ordenades alfabeticament.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void D1(StreamReaderEnumerable sr)
        {
            Console.WriteLine("Linies en ordre alfabetic: ");
            foreach (string nom in sr.OrderBy(n => n))
            {
                Console.WriteLine(nom);
            }
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra les línies del fitxer des de la tercera fins a la cinquena (incloses).
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void E1(StreamReaderEnumerable sr)
        {
            Console.WriteLine("Linies del 3 al 5");
            foreach (string linia in sr.Skip(2).Take(3))
            {
                Console.WriteLine(linia);
            }
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra la primera paraula de cada línia del fitxer.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void F1(StreamReaderEnumerable sr)
        {
            Console.WriteLine("La primera paraula de cada linia es: ");
            foreach (string linia in sr.Select(n => n.Substring(0, n.IndexOf(" "))))
            {
                Console.WriteLine(linia);
            }
            Console.WriteLine();
        }

        /// <summary>
        /// Calcula i mostra la longitud mitjana de totes les línies del fitxer.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void G1(StreamReaderEnumerable sr)
        {
            Console.WriteLine($"La llargada mitja de les linies es de {Math.Round(sr.Average(n => n.Length), 2)} lletres");
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra l'últim element del fitxer.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void H1(StreamReaderEnumerable sr)
        {
            Console.WriteLine($"L'ultim element es: {sr.Last()}");
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra les línies del fitxer en les quals la primera paraula té més de 6 lletres de longitud.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void I1(StreamReaderEnumerable sr)
        {
            Console.WriteLine("Linies que la primera paraula té mes de 6 lletres: ");
            foreach (string line in sr.Where(n => n.Substring(0, n.IndexOf(" ")).Length > 6))
            {
                Console.WriteLine(line);
            }
            Console.WriteLine();
        }

        /// <summary>
        /// Mostra cada línia del fitxer juntament amb el numero de vocals que te la linia.
        /// </summary>
        /// <param name="sr">La seqüència enumerable de línies del fitxer.</param>
        public static void J1(StreamReaderEnumerable sr)
        {
            Console.WriteLine("Linies amb el número de vocals:");
            foreach (string linia in sr.Select(n => $"{n}  (Vocals: {n.Count(c => "aeiouAEIOU".Contains(c))})"))
            {
                Console.WriteLine(linia);
            }
            Console.WriteLine();
        }
    }
}