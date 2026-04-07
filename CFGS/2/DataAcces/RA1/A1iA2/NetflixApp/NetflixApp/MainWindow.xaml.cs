using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using Microsoft.Win32;
using NetflixApp.DAO;
using NetflixApp.Vistes;

namespace NetflixApp
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        private DAOFactory factory = new DAOFactory();
        private IDAO dao = null;
        public MainWindow()
        {

            InitializeComponent();
            dao = factory.Selector();
        }

        public IDAO Dao
        {
            get { return dao; }
        }

        private void BtnGenere_Click(object sender, RoutedEventArgs e)
        {
            MenuGenere menuGenere = new MenuGenere(this);
            menuGenere.Show();
            this.Close();

        }

        private void BtnIndex_Click(object sender, RoutedEventArgs e)
        {
            SelectByIndex selectByIndex = new SelectByIndex(this);
            selectByIndex.Show();
            this.Close();
        }

        private void BtnLlista_Click(object sender, RoutedEventArgs e)
        {
            MenuLlista menuLlista = new MenuLlista(this);
            menuLlista.Show();
            this.Close();
        }

        private void BtnId_Click(object sender, RoutedEventArgs e)
        {
            MenuId menuId = new MenuId(this);
            menuId.Show();
            this.Close();
        }

        private void BtnPreMerge_Click(object sender, RoutedEventArgs e)
        {
            MenuPreMerge menuPreMerge = new MenuPreMerge(this);
            menuPreMerge.Show();
            this.Close();
        }

        private void btnMerge_Click(object sender, RoutedEventArgs e)
        {
            MenuMerge menuMerge = new MenuMerge(this);
            menuMerge.Show();
            this.Close();
        }
    }
}