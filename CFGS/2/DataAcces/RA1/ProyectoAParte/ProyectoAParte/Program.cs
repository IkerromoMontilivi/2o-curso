using System.Text;

namespace ProyectoAParte
{
    internal class Program
    {
        static void Main(string[] args)
        {
            string dni = "41566677L";
            FileStream fileStream = new FileStream("output.bin", FileMode.Create);
            BinaryWriter binaryWriter = new BinaryWriter(fileStream, encoding : Encoding.Default);
            binaryWriter.Write(dni);
            binaryWriter.Close();
        }
    }
}

