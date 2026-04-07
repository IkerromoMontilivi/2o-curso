using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using A4.Model;

namespace A4.Interficie
{
    internal class DAODirectAccessImpl : IDAODirectAccess
    {
        private FileStream fs;
        private BinaryReader reader;
        private BinaryWriter writer;
        public const int LONGITUD_R = 18;
        /// <summary>
        /// Constructor. Obre el fitxer indicat en mode lectura/escriptura binaria.
        /// </summary>
        public DAODirectAccessImpl(string ruta){
            fs = new FileStream(ruta, FileMode.OpenOrCreate, FileAccess.ReadWrite);
            reader = new BinaryReader(fs);
            writer = new BinaryWriter(fs); 
        }

        /// <summary>
        /// Cerca i retorna una persona pel seu DNI.
        /// </summary>
        /// <param name="DNI">El DNI de la persona a buscar.</param>
        public Persona AccedirPerDNI(string DNI)
        {
            int i = 0;
            bool trobat = false;
            Persona persona = null;
            while(i < fs.Length && !trobat)
            {
                fs.Seek(i, SeekOrigin.Begin);
                string dniT = reader.ReadString();
                if(dniT == DNI)
                {
                    trobat = true;
                    persona = new Persona(dniT, reader.ReadDouble());
                }

                i = i + 18;
            }

            return persona;
        }

        /// <summary>
        /// Accedeix a un registre concret dins del fitxer segons el seu número.
        /// </summary>
        /// <param name="nRegistre">Número de registre</param>
        public Persona AccedirPerNRegistre(int nRegistre)
        {
            int pos = (nRegistre - 1) * 18;
            Persona persona = null;
            if(pos >= 0 || pos < fs.Length)
            {
                fs.Seek(pos, SeekOrigin.Begin);
                persona = new Persona(reader.ReadString(), reader.ReadDouble());

            }

            return persona;
            
        }

        /// <summary>
        /// Afegeix una nova persona al final del fitxer.
        /// </summary>
        /// <param name="persona">Objecte Persona que es vol afegir.</param>
        public void AfegirNouRegistre(Persona persona)
        {
            fs.Position = fs.Length;
            writer.Write(persona.Dni);writer.Write(persona.Sou);
        }

        /// <summary>
        /// Tanca correctament els fluxos oberts (lector, escriptor i fitxer).
        /// </summary>
        public void Close(){ 
            reader.Close();
            writer.Close();
            fs.Close(); 
        }
    }
}
