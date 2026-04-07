using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Shapes;

namespace NetflixApp.Vistes
{
    /// <summary>
    /// Interaction logic for MenuGenere.xaml
    /// </summary>
    public partial class MenuGenere : Window
    {
        MainWindow mainWindow;
        public MenuGenere(MainWindow mainWindow)
        {
            InitializeComponent();
            this.mainWindow = mainWindow;
        }

        private void BtnAcceptar_Click(object sender, RoutedEventArgs e)
        {

            int numResult = mainWindow.Dao.SelectByGenre(TxtGenere.Text);
            MessageBox.Show($"Numero de resultats: {numResult}\nNewTitles guardats a \"outputFile.txt\"", "Resultats", MessageBoxButton.OK, MessageBoxImage.Information);
            mainWindow = new MainWindow();
            mainWindow.Show();
            this.Close();
            
        }

        private void BtnCancelar_Click(object sender, RoutedEventArgs e)
        {
            mainWindow = new MainWindow();
            mainWindow.Show();
            this.Close();
        }
    }
}
