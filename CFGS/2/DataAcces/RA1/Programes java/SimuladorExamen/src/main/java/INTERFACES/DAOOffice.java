package INTERFACES;

import java.sql.SQLException;
import java.util.List;

import model.Office;

public interface DAOOffice extends AutoCloseable{

	/**
	 * Recupera una oficina de la base de dades utilitzant el seu codi.
	 *
	 * @param officeCode El codi de l'oficina a cercar (clau primària).
	 * @return Un objecte Office, o null si no es troba l'oficina.
	 * @throws SQLException Si ocurreix un error durant l'execució de la consulta.
	 */
	public Office GetOffice(String officeCode) throws SQLException;
	
	/**
	 * Actualitza la ciutat i/o el codi postal d'una oficina existent a la base de dades.
	 *
	 * @param unaOffice L'objecte Office que conté les dades actualitzades.
	 * @return El nombre de files afectades per l'actualització (1 si existeix, 0 si no).
	 * @throws SQLException Si ocurreix un error durant l'execució de l'actualització.
	 */
	public int UpdateOffice(Office unaOffice)throws SQLException;
	
	
	/**
	 * Actualitza una llista d'oficines a la base de dades en una sola transacció.
	 * Si una oficina no existeix o hi ha un error, es fa un rollback 
	 * de tots els canvis per mantenir la integritat de les dades.
	 *
	 * @param oficines La List d'objectes Office amb les dades a actualitzar.
	 * @return true si totes les oficines s'han actualitzat correctament, false en cas contrari.
	 * @throws SQLException Si ocorre un error inesperat durant l'accés a la base de dades.
	 */
	public boolean UpdateOffices(List<Office> oficines) throws SQLException;
	
	
	/**
	 * Tanca els recursos del DAO (PreparedStatements, etc.).
	 * @throws Exception Si ocurreix un error al tancar algun recurs.
	 */
	@Override
    void close() throws Exception;
}
