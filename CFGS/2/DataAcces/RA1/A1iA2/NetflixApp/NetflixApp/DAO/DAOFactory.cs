using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace NetflixApp.DAO
{
    public class DAOFactory
    {
        public IDAO Selector()
        {
            return new IDAOImp();
        }
    }
}
