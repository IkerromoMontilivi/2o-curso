namespace comprovar_mierda
{
    internal class Program
    {
        static void Main(string[] args)
        {
            StreamReader sr1 = new StreamReader("1.txt");
            StreamReader sr2 = new StreamReader("2.txt");
            HashSet<string> list = new HashSet<string>();
            string line = sr1.ReadLine();
            while (line != null)
            {
                list.Add(line.Split()[0]);
                line = sr1.ReadLine();
            }
            sr1.Close();
            line = sr2.ReadLine();
            while (line != null) {
                if (list.Add(line.Split()[0]))
                {
                    Console.WriteLine(line);
                }
                line = sr2.ReadLine();
             }
            sr2.Close();
        }
    }
}
