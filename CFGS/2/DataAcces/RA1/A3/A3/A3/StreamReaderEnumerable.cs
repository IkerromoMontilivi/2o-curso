using System;
using System.Collections;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace A3
{
    internal class StreamReaderEnumerable : IEnumerable<string>
    {
        private string fileName;

        public StreamReaderEnumerable(string fileName)
        {
            this.fileName = fileName;
        }

        public IEnumerator<string> GetEnumerator()
        {
            /*
            StreamReader sr = new StreamReader(fileName);
            while(sr.Peek() != -1)
            {
                yield return sr.ReadLine();
            }
            sr.Close();
            */
            return new MyStreamReaderEnumerator(fileName);
        }

        IEnumerator IEnumerable.GetEnumerator()
        {
            return this.GetEnumerator();
        }

        internal class MyStreamReaderEnumerator : IEnumerator<string>
        {
            private StreamReader sr;
            private string current;

            public MyStreamReaderEnumerator(string fileName)
            {
                this.sr = new StreamReader(fileName);
                current = null;
            }

            public string Current => current;

            object IEnumerator.Current => Current;

            public void Dispose()
            {
                sr.Close();
            }

            public bool MoveNext()
            {
                bool result = true;

                if (sr.Peek() != -1)
                {
                    current = sr.ReadLine();
                }
                else
                {
                    result = false;
                }

                    return result;
            }

            public void Reset()
            {
                sr.DiscardBufferedData();
                sr.BaseStream.Seek(0, SeekOrigin.Begin);
                current = null;
            }
        }
    }
}
