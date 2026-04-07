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
using NetflixApp.Model;

namespace NetflixApp.Vistes
{
    /// <summary>
    /// Interaction logic for SelectByIndex.xaml
    /// </summary>
    public partial class SelectByIndex : Window
    {
        MainWindow mainWindow;
        public SelectByIndex(MainWindow mainWindow)
        {
            InitializeComponent();
            this.mainWindow = mainWindow;
        }


        private void BtnAcceptar_Click(object sender, RoutedEventArgs e)
        {
            int index = Convert.ToInt32(TxtIndex.Text);
            RawTitle trobat = mainWindow.Dao.SelectByIndex(index);
            MessageBox.Show(trobat.ToString(), "Resultat", MessageBoxButton.OK, MessageBoxImage.Information);
        }

        private void TxtIndex_PreviewTextInput(object sender, TextCompositionEventArgs e)
        {
            e.Handled = !e.Text.All(char.IsDigit);
        }

        private void BtnCancelar_Click(object sender, RoutedEventArgs e)
        {
            mainWindow = new MainWindow();
            mainWindow.Show();
            this.Close();
        }
    }
}
