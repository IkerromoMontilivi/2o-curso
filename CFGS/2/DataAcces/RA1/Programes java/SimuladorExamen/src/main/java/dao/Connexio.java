package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsable d'establir i gestionar la connexió
 * a la base de dades MySQL
 */
public class Connexio {
    // URL per a la connexió a la base de dades 'miniatures' per defecte.
    private String connectionString = "jdbc:mysql://localhost:3306/miniatures?serverTimezone=UTC";
    private Connection cn;

    /**
     * Constructor que inicialitza la connexió utilitzant l'URL de connexió per defecte.
     */
    public Connexio() {
        cn = connectDb(connectionString);
    }

    /**
     * Constructor que inicialitza la connexió utilitzant una URL de connexió personalitzada.
     *
     * @param cadenaDeConnexio L'URL de connexió JDBC a utilitzar.
     */
    public Connexio(String cadenaDeConnexio) {
        connectionString = cadenaDeConnexio;
        cn = connectDb(connectionString);
    }

    /**
     * Retorna l'objecte de connexió establert amb la base de dades.
     *
     * @return L'objecte Connection si ha fet la connexio, o null en cas d'error.
     */
    public Connection getConnection() {
        return cn;
    }

    /**
     * Mètode privat per establir la connexió a la base de dades.
     * Utilitza les credencials hardcoded "root" i "".
     *
     * @param connectionURL La cadena de connexió a utilitzar.
     * @return L'objecte Connection establert.
     */
    private Connection connectDb(String connectionURL) {
    	try {
            return DriverManager.getConnection(connectionURL, "root", "");
        } catch (SQLException e) {
            System.out.println("Error: "+e.getMessage());
            return null;
        }
    }
}