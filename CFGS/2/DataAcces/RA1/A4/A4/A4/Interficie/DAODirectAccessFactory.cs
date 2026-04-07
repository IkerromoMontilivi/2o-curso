using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace A4.Interficie
{
    internal class DAODirectAccessFactory
    {
        public DAODirectAccessFactory() {
        }

        public static IDAODirectAccess SelectDao(string ruta)
        {
            return new DAODirectAccessImpl(ruta);
        }
    }
}
