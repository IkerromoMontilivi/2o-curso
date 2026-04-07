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
    /// Interaction logic for MenuId.xaml
    /// </summary>
    public partial class MenuId : Window
    {
        MainWindow mainWindow;
        public MenuId(MainWindow mainWindow)
        {
            InitializeComponent();
            this.mainWindow = mainWindow;
        }


        private void BtnAcceptar_Click(object sender, RoutedEventArgs e)
        {
            string id = TxtId.Text;
            RawTitle trobat = mainWindow.Dao.SelectById(id);
            MessageBox.Show(trobat.ToString(), "Resultat", MessageBoxButton.OK, MessageBoxImage.Information);
        }

        private void BtnCancelar_Click(object sender, RoutedEventArgs e)
        {
            mainWindow = new MainWindow();
            mainWindow.Show();
            this.Close();
        }
    }
}
