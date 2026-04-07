using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace NetflixApp.Model
{
    public class RawTitle
    {
        private int index;
        private string id;
        private string title;
        private string type;
        private int release_year;
        private double seasons;
        private double imdb_score;
        private double imdb_votes;

        public RawTitle(int index, string id, string title, string type, int release_year, double seasons, double imdb_score, double imdb_votes)
        {
            this.index = index;
            this.id = id;
            this.title = title;
            this.type = type;
            this.release_year = release_year;
            this.seasons = seasons;
            this.imdb_score = imdb_score;
            this.imdb_votes = imdb_votes;
        }

        public int Index { get { return index; } }
        public string Id { get { return id; } }
        public string Title { get { return title; } }
        public string Type { get { return type; } }
        public int ReleaseYear { get { return release_year; } }
        public double Seasons { get { return seasons; } }
        public double ImdbScore { get { return imdb_score; } }
        public double ImdbVotes { get { return imdb_votes; } }

        public override string ToString()
        {
            return $"{Index};{Id};{Title};{Type};{ReleaseYear};{Seasons};{ImdbScore};{ImdbVotes}";
        }
    }
}
