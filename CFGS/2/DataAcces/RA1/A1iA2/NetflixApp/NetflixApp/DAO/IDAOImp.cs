using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading.Tasks;
using System.Windows.Media.Animation;
using System.Windows.Shapes;
using NetflixApp.Model;

namespace NetflixApp.DAO
{
    internal class IDAOImp : IDAO
    {
        string fitxer = "raw_titles.csv";
        public RawTitle GetRawTitle(string linia)
        {
            string[] parts = Regex.Split(linia, ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
            if (parts[9] == "")
                parts[9] = "0";
            if (parts[11] == "")
                parts[11] = "0";
            if (parts[12] == "")
                parts[12] = "0";
            return new RawTitle(Convert.ToInt32(parts[0]), parts[1], parts[2], parts[3], Convert.ToInt32(parts[4]), Convert.ToDouble(parts[9]), Convert.ToDouble(parts[11]), Convert.ToDouble(parts[12]));
        }
        public int SelectByGenre(string genre)
        {
            StreamReader sr = new StreamReader(fitxer);
            StreamWriter sw = new StreamWriter("outputFile.txt");

            string linia = sr.ReadLine();
            List<string> results = new List<string>();
            while (linia != null) {
                string[] parts = Regex.Split(linia, ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                string genereLinia = parts[7];
                if (genereLinia.Contains(genre)){
                    results.Add($"{parts[0]};{parts[1]};{parts[2]};{genereLinia}");
                }
                linia = sr.ReadLine();
            }
            sr.Close();

            foreach (string line in results)
            {
                sw.WriteLine(line);
            }
            sw.Close();

            return results.Count;
        }

        public RawTitle SelectByIndex(int index)
        {
            StreamReader sr = new StreamReader(fitxer);
            sr.ReadLine();
            string linia = sr.ReadLine();
            bool breakLoop = false;
            RawTitle trobat = null;
            while (linia != null && !breakLoop)
            {
                RawTitle actual = GetRawTitle(linia);
                if(actual.Index == index)
                {
                    trobat = actual;
                    breakLoop = true;
                }
                else if(actual.Index > index)
                {
                    breakLoop = true;
                }
                linia = sr.ReadLine();
            }
            return trobat;
        }

        public RawTitle SelectById(string id)
        {
            StreamReader sr = new StreamReader(fitxer);
            sr.ReadLine();
            string linia = sr.ReadLine();
            bool breakLoop = false;
            RawTitle trobat = null;
            while (linia != null && !breakLoop)
            {
                RawTitle actual = GetRawTitle(linia);
                if (actual.Id == id)
                {
                    trobat = actual;
                    breakLoop = true;
                }
                linia = sr.ReadLine();
            }
            return trobat;
        }

        public RawTitle[] ReadTitles(int index, int length)
        {
            StreamReader sr = new StreamReader(fitxer);
            sr.ReadLine();
            string linia = sr.ReadLine();
            bool breakLoop = false;
            RawTitle[] trobats = new RawTitle[length];
            int cont = 0;
            while (linia != null && !breakLoop)
            {
                RawTitle actual = GetRawTitle(linia);
                if (actual.Index >= index+length)
                {
                    breakLoop = true;
                }
                else if (actual.Index >= index)
                {
                    trobats[cont] = actual;
                    cont++;
                }
                
                linia = sr.ReadLine();
            }

            if(cont < length)
            {
                Array.Resize(ref trobats, cont);
            }

            return trobats;
        }

        public void PreMerge(RawTitle[] titles, string outputFileName)
        {
            List<RawTitle> rawTitlesList = titles.ToList();
            List<RawTitle> outputList = new List<RawTitle>();

            while(rawTitlesList.Count > 0) { 
                RawTitle mesGran = rawTitlesList[0];
                foreach (RawTitle title in rawTitlesList)
                {
                    if (title.ImdbScore >= mesGran.ImdbScore)
                    {
                        mesGran = title;
                    }
                }
                outputList.Add(mesGran);
                rawTitlesList.Remove(mesGran);
            }

            StreamWriter sw = new StreamWriter(outputFileName);
            foreach (RawTitle title in outputList)
            {
                sw.WriteLine(title.ToString());
            }
            sw.Close();
        }

        public int Merge(string inputFileName1, string inputFileName2, string outputFileName)
        {
            int total = 0;

            StreamReader sr1 = new StreamReader(inputFileName1);
            StreamReader sr2 = new StreamReader(inputFileName2);
            StreamWriter sw = new StreamWriter(outputFileName);

            string line1 = sr1.ReadLine();
            string line2 = sr2.ReadLine();

            RawTitle title1 = GetRawTitle(line1);
            RawTitle title2 = GetRawTitle(line2);

            while (line1 != null && line2 != null)
            {
                if (title1.ImdbScore <= title2.ImdbScore)
                {
                    sw.WriteLine(line1);
                    total++;

                    line1 = sr1.ReadLine();
                    if (line1 != null)
                    {
                        title1 = GetRawTitle(line1);
                    }
                }
                else
                {
                    sw.WriteLine(line2);
                    total++;

                    line2 = sr2.ReadLine();
                    if (line2 != null)
                    {
                        title2 = GetRawTitle(line2);
                    }
                }
            }

            while (line1 != null)
            {
                sw.WriteLine(line1);
                total++;
                line1 = sr1.ReadLine();
            }

            while (line2 != null)
            {
                sw.WriteLine(line2);
                total++;
                line2 = sr2.ReadLine();
            }

            sr1.Close();
            sr2.Close();
            sw.Close();

            return total;
        }
    }
}
