package INTERFACES;

import java.sql.SQLException;
import java.util.List;

import model.ProductLine;

/**
 * Defineix el contracte per als objectes d'accés a dades (DAO)
 * de l'entitat ProductLine (línies de producte).
 */
public interface DAOProductLine extends AutoCloseable {
	
	/**
	 * Recupera una línia de producte de la base de dades utilitzant el seu codi.
	 *
	 * @param codi El codi de la línia de producte a cercar (clau primària).
	 * @return Un objecte ProductLine, o null si no es troba el codi.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	ProductLine getProductLine(String codi) throws SQLException;
	
	/**
	 * Recupera una llista de totes les línies de producte existents.
	 *
	 * @return Una List d'objectes ProductLine.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	List<ProductLine> getAllProductLines() throws SQLException;
	
	/**
	 * Tanca els recursos del DAO (PreparedStatements, etc.).
	 * @throws Exception Si ocurreix un error al tancar algun recurs.
	 */
	@Override
    void close() throws Exception;
	
	boolean InsertProductLines(List<ProductLine> productLines) throws SQLException;
}