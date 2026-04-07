using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using A4.Model;

namespace A4.Interficie
{
    internal interface IDAODirectAccess
    {
        /// <summary>
        /// Accedeix a una persona pel seu número de registre.
        /// </summary>
        Persona AccedirPerNRegistre(int nRegistre);
        
        /// <summary>
        /// Accedeix a una persona pel seu DNI.
        /// </summary>
        Persona AccedirPerDNI(string DNI);

        /// <summary>
        /// Afegeix un nou registre de persona al sistema d'emmagatzematge.
        /// </summary>
        void AfegirNouRegistre(Persona persona);

        /// <summary>
        /// Tanca la connexió amb el sistema d'emmagatzematge.
        /// </summary>
        void Close();

    }
}
