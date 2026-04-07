using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace A4.Model
{
    internal class Persona
    {
        private string dni;
        private double sou;
        public Persona(string dni, double sou) {
            this.dni = dni;
            this.sou = sou;
        }

        public string Dni {  get { return dni; } }
        public double Sou { get { return sou; } }

        public override string ToString()
        {
            return dni + " " + sou.ToString();
        }
    }
}
