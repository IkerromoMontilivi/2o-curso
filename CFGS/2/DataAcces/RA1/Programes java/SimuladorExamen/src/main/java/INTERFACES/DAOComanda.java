package INTERFACES;
import java.sql.SQLException;
import java.util.List;

/**
 * Defineix el contracte per als objectes d'accés a dades (DAO)
 * de l'entitat Comanda.
 */
import model.Comanda;
import model.OrderDetail;
public interface DAOComanda extends AutoCloseable{
	/**
	 * Recupera una comanda de la base de dades utilitzant el seu número.
	 *
	 * @param orderNumber El número únic de la comanda a cercar.
	 * @return Un objecte Comanda, o null si la comanda no es troba.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	public Comanda GetComanda(int orderNumber) throws SQLException;
	
	/**
	 * Tanca els recursos del DAO (PreparedStatements, etc.).
	 * @throws Exception Si ocurreix un error al tancar algun recurs.
	 */
	@Override
    public void close() throws Exception;
	
	public boolean UpdateOrderDetails(int orderNumber, List<OrderDetail> articles, double granTotal) throws SQLException;
}
