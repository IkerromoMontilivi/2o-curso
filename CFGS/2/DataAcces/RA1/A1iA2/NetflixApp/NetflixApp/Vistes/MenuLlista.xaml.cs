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
    /// Interaction logic for MenuLlista.xaml
    /// </summary>
    public partial class MenuLlista : Window
    {
        MainWindow mainWindow;
        public MenuLlista(MainWindow mainWindow)
        {
            InitializeComponent();
            this.mainWindow = mainWindow;
        }

        private void TxtILength_PreviewTextInput(object sender, TextCompositionEventArgs e)
        {
            e.Handled = !e.Text.All(char.IsDigit);
        }

        private void TxtIdndex_PreviewTextInput(object sender, TextCompositionEventArgs e)
        {
            e.Handled = !e.Text.All(char.IsDigit);
        }

        private void BtnAcceptar_Click(object sender, RoutedEventArgs e)
        {
            int index = Convert.ToInt32(TxtIndex.Text);
            int length = Convert.ToInt32(TxtLength.Text);
            RawTitle[] trobats = mainWindow.Dao.ReadTitles(index, length);
            MessageBox.Show($"{trobats[0]}\n.\n.\n.\n{trobats[trobats.Count()-1]}", "Resultats", MessageBoxButton.OK, MessageBoxImage.Information);

        }

        private void BtnCancelar_Click(object sender, RoutedEventArgs e)
        {
            mainWindow = new MainWindow();
            mainWindow.Show();
            this.Close();
        }
    }
}
