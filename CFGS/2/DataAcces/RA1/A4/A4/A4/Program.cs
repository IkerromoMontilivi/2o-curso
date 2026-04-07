using System.Text;
using A4.Interficie;
using A4.Model;

namespace A4
{
    internal class Program
    {
        /// <summary>
        /// Mostra el menú principal.
        /// </summary>
        static void Main(string[] args)
        {
            ConsoleKey tecla;
            IDAODirectAccess dao = DAODirectAccessFactory.SelectDao("SOUS.bin");
            do
            {
                Console.Clear();
                Console.WriteLine("=== MENÚ PRINCIPAL ===");
                Console.WriteLine("1. Cercar per Numero de Registre");
                Console.WriteLine("2. Accedir per DNI");
                Console.WriteLine("3. Afegir registre");


                Console.WriteLine("0. Sortir");
                Console.WriteLine("\nPrem una tecla:");

                tecla = Console.ReadKey().Key; 
                switch (tecla)
                {
                    case ConsoleKey.D1:
                        {
                            Console.Clear();
                            BuscarPerNRegistre(dao);
                            Continuar();
                        }
                        break;
                    case ConsoleKey.D2:
                        {
                            Console.Clear();
                            BuscarPerDNI(dao);
                            Continuar();
                        }
                        break;
                    case ConsoleKey.D3:
                        
                        break;
                    case ConsoleKey.D0:
                        Console.WriteLine("Ok Bye");
                        break;
                }

            } while (tecla != ConsoleKey.D0);
        }

        /// <summary>
        /// Pausa l'execució fins que l'usuari premi una tecla.
        /// </summary>
        public static void Continuar()
        {
            Console.WriteLine("Prem una tecla per continuar");
            Console.ReadKey();
        }

        /// <summary>
        /// Cerca una persona pel seu número de registre i mostra el resultat.
        /// </summary>
        public static void BuscarPerNRegistre(IDAODirectAccess dao)
        {
            int num = 1;
            bool valid = false;

            while (!valid)
            {
                Console.WriteLine("Introdueix el número de registre desitjat:");
                string input = Console.ReadLine();

                try
                {
                    num = Convert.ToInt32(input);
                    valid = true;
                }
                catch
                {
                    Console.WriteLine("Introdueix un numero valid.\n");
                }
            }

            Persona persona = dao.AccedirPerNRegistre(num);

            if (persona == null)           
                Console.WriteLine("Persona no trobada");
            
            else 
                Console.WriteLine($"Persona: {persona.ToString()}");

        }

        /// <summary>
        /// Cerca una persona pel seu DNI i mostra el resultat.
        /// </summary>
        public static void BuscarPerDNI(IDAODirectAccess dao)
        {
            Console.WriteLine("Introdueix el DNI de la persona:");
            string dni = Console.ReadLine();

            Persona persona = dao.AccedirPerDNI(dni);

            if (persona == null)
                Console.WriteLine("Persona no trobada");
            else
                Console.WriteLine($"Persona: {persona.ToString()}");
        }

        /// <summary>
        /// Demana les dades d'una nova persona i les afegeix al registre.
        /// </summary>
        public static void AfegirPersona(IDAODirectAccess dao)
        {
            Console.WriteLine("Escriu el dni: ");
            string dni = Console.ReadLine();

            double sou = 0;
            bool valid = false;

            while (!valid)
            {
                Console.WriteLine("Escriu el sou (max 4 digits):");
                string input = Console.ReadLine();

                try
                {
                    sou = Convert.ToDouble(input);
                }
                catch
                {
                    Console.WriteLine("Has d’introduir un sou vàlid\n");
                }
            }
        }
    }
}
