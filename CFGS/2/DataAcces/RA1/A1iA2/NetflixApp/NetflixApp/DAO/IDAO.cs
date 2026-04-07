using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using NetflixApp.Model;

namespace NetflixApp.DAO
{
    public interface IDAO
    {

        int SelectByGenre(String genre);
        RawTitle SelectByIndex(int index);
        RawTitle SelectById(string id);
        RawTitle[] ReadTitles(int index, int length);
        void PreMerge(RawTitle[] titles, string outputFileName);
        int Merge(string inputFileName1, string inputFileName2, string outputFileName);
    }
}
