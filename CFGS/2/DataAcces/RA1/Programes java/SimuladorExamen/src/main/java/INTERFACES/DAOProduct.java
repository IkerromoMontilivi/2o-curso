package INTERFACES;
import java.sql.SQLException;
import java.util.List;

import model.Product;

/**
 * Defineix el contracte per als objectes d'accés a dades (DAO)
 * de l'entitat Product.
 */
public interface DAOProduct extends AutoCloseable{
	
	/**
	 * Recupera un producte de la base de dades utilitzant el seu codi.
	 *
	 * @param codiProducte El codi del producte a cercar (clau primària).
	 * @return Un objecte Product, o null si no es troba el producte.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	public Product GetProduct(String codiProducte) throws SQLException;
	
	/**
	 * Actualitza el preu de compra (buyPrice) d'un producte aplicant un percentatge de variació.
	 *
	 * @param productCode El codi del producte a actualitzar.
	 * @param percentatge El percentatge de variació del preu.
	 * @return El nombre de files afectades per l'actualització.
	 * @throws SQLException Si ocurreix un error durant l'execució de l'actualització.
	 */
	public int UpdateBuyPrice(String productCode, double percentatge)throws SQLException;
	
	/**
	 * Recupera una llista de tots els productes que pertanyen a una línia de producte específica.
	 *
	 * @param productLine La línia de producte per la qual cercar.
	 * @return Una List d'objectes Product que coincideixen amb la línia.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	public List<Product> GetProductsByProductLine(String productLine)throws SQLException;
	
	/**
	 * Tanca els recursos del DAO (PreparedStatements, etc.).
	 * @throws Exception Si ocurreix un error al tancar algun recurs.
	 */
	@Override
    public void close() throws Exception;
	
	 public int UpdateStock(String productCode, double quantityChange) throws SQLException;
	 
	 boolean InsertProducts(List<Product> products) throws SQLException;
}