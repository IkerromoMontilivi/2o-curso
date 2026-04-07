package IMPLEMENTATIONS;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import INTERFACES.DAOProductLine;
import model.ProductLine;

/**
 * Implementació de la interfície DAOProductLine
 * per a la recuperació i inserció de línies de producte ('productlines') de la base de dades.
 */
public class DAOProductLineImpl implements DAOProductLine {

	private Connection c;
	private PreparedStatement pSGetProductLine;
	private PreparedStatement pSGetAllProductLines;
	/**
	 * Sentència preparada per a la crida al procediment emmagatzemat d'inserció.
	 */
	private CallableStatement cSInsertProductLine;

	/**
	 * Constructor que inicialitza la connexió a la base de dades i fa tots els 
	 * preparedStatements i callableStatements necessaris.
	 *
	 * @param c La connexió a la base de dades.
	 * @throws SQLException Si ocurreix un error durant la preparació de les sentències SQL.
	 */
	public DAOProductLineImpl(Connection c) throws SQLException {
		this.c = c;
		pSGetProductLine = c.prepareStatement("select productLine, textDescription from productlines where productLine = ?");
		pSGetAllProductLines = c.prepareStatement("select * from productlines");
		
		String sCallInsertProductLine = "{CALL insert_PL(?, ?)}";
		cSInsertProductLine = c.prepareCall(sCallInsertProductLine);
	}

	/**
	 * Executa la crida al procediment emmagatzemat per a inserir una sola línia.
	 *
	 * @param codi El codi de la línia de producte.
	 * @param descripcio La descripció de la línia de producte.
	 * @throws SQLException Si ocurreix un error en l'execució.
	 */
	public void InsertProductLine(String codi, String descripcio) throws SQLException {
		cSInsertProductLine.setString(1, codi);
		cSInsertProductLine.setString(2, descripcio);
		cSInsertProductLine.executeUpdate();
	}

	/**
	 * Insereix una llista de línies de producte utilitzant una transacció.
	 * Si una falla, es fa rollback de totes.
	 *
	 * @param productLines Llista d'objectes ProductLine a inserir.
	 * @return true si la transacció s'ha completat amb èxit.
	 * @throws SQLException Si ocurreix un error durant la transacció.
	 */
	@Override
	public boolean InsertProductLines(List<ProductLine> productLines) throws SQLException {
		boolean fet = false;
		try {
			c.setAutoCommit(false);
			for (ProductLine pL : productLines) {
				InsertProductLine(pL.getProductLine(), pL.getProductDescription());
			}
			c.commit();
			fet = true;
		} catch (SQLException e) {
			c.rollback();
			System.out.println("Transaction rolled back due to an exception: " + e.getMessage());
			throw e;
		} finally {
			c.setAutoCommit(true);
		}
		return fet;
	}

	/**
	 * Recupera una línia de producte específica utilitzant el seu codi (clau primària).
	 *
	 * @param codi El codi de la línia de producte a cercar.
	 * @return Un objecte ProductLine, o null si no es troba el codi.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	public ProductLine getProductLine(String codi) throws SQLException {
		ResultSet rs = null;
		try {
			pSGetProductLine.setString(1, codi);
			rs = pSGetProductLine.executeQuery();
			if (rs.next()) {
				ProductLine pl = rsToProductLineModel(rs);
				return pl;
			}
			return null;
		} finally {
			if (rs != null) {
				rs.close();
			}
		}
	}

	/**
	 * Recupera una llista de totes les línies de producte existents a la base de dades.
	 *
	 * @return Una List d'objectes ProductLine.
	 * @throws SQLException Si ocorre un error durant l'execució de la consulta.
	 */
	public List<ProductLine> getAllProductLines() throws SQLException {
		ResultSet rs = null;
		List<ProductLine> list = new ArrayList<ProductLine>();
		try {
			rs = pSGetAllProductLines.executeQuery();
			while (rs.next()) {
				list.add(rsToProductLineModel(rs));
			}
			return list;
		} finally {
			if (rs != null) {
				rs.close();
			}
		}
	}

	/**
	 * Mètode privat que transforma un registre d'un resultSet en un objecte ProductLine.
	 *
	 * @param rs El ResultSet del qual extreure les dades.
	 * @return Un objecte ProductLine amb les dades extretes.
	 * @throws SQLException Si hi ha un error en accedir a les columnes del ResultSet.
	 */
	private ProductLine rsToProductLineModel(ResultSet rs) throws SQLException {
		return new ProductLine(rs.getString("productLine"), rs.getString("textDescription"));
	}

	/**
	 * Tanca tots els recursos SQL oberts (statements).
	 * * @throws Exception Si ocurreix un error en tancar algun recurs.
	 */
	@Override
	public void close() throws Exception {
		if (pSGetProductLine != null) {
			pSGetProductLine.close();
		}
		if (pSGetAllProductLines != null) {
			pSGetAllProductLines.close();
		}
		if (cSInsertProductLine != null) {
			cSInsertProductLine.close();
		}
	}
}