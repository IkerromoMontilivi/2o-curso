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
using Microsoft.Win32;
using NetflixApp.Model;

namespace NetflixApp.Vistes
{
    /// <summary>
    /// Interaction logic for MenuLlista.xaml
    /// </summary>
    public partial class MenuMerge : Window
    {
        MainWindow mainWindow;
        public MenuMerge(MainWindow mainWindow)
        {
            InitializeComponent();
            this.mainWindow = mainWindow;
        }

        

        private void BtnCancelar_Click(object sender, RoutedEventArgs e)
        {
            mainWindow = new MainWindow();
            mainWindow.Show();
            this.Close();
        }

        private void BtnFitxer1_Click(object sender, RoutedEventArgs e)
        {
            OpenFileDialog openFileDialog = new OpenFileDialog();
            openFileDialog.Title = "Selecciona el primer fitxer";
            openFileDialog.ShowDialog();
            TxtFitxer1.Content = openFileDialog.FileName;
        }

        private void BtnFitxer2_Click(object sender, RoutedEventArgs e)
        {
            OpenFileDialog openFileDialog = new OpenFileDialog();
            openFileDialog.Title = "Selecciona el segon fitxer";
            openFileDialog.ShowDialog();
            TxtFitxer2.Content = openFileDialog.FileName;
        }

        private void BtnFitxerSortida_Click(object sender, RoutedEventArgs e)
        {
            OpenFileDialog openFileDialog = new OpenFileDialog();
            openFileDialog.Title = "Selecciona el fitxer de sortida";
            openFileDialog.ShowDialog();
            TxtFitxerSortida.Content = openFileDialog.FileName;
        }

        private void BtnFusionar_Click(object sender, RoutedEventArgs e)
        {
            int count = mainWindow.Dao.Merge(TxtFitxer1.Content.ToString(), TxtFitxer2.Content.ToString(), TxtFitxerSortida.Content.ToString());
            MessageBox.Show($"S'han guardat {count} linies");
        }
    }
}
