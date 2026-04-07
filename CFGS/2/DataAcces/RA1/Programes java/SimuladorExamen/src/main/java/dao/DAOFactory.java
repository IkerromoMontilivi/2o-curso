package dao;

import java.sql.SQLException;

import IMPLEMENTATIONS.DAOComandaImpl;
import IMPLEMENTATIONS.DAOOfficeImpl;
import IMPLEMENTATIONS.DAOProductImpl;
import IMPLEMENTATIONS.DAOProductLineImpl;

/**
 * Classe Factory responsable de crear les instàncies dels
 * DAO i gestionar la connexió única a la base de dades.
 */
public class DAOFactory implements AutoCloseable{

	/**
	 * Enumeració que defineix els tipus d'entitats per les quals es pot crear un DAO.
	 */
	public enum InstanceType{PRODUCTLINE,PRODUCT,ORDER,OFFICE};
	
	private Connexio c;
	
	/**
	 * Constructor que inicialitza la connexió a la base de dades.
	 * @throws SQLException Si ocurreix un error durant la connexió.
	 */
	public DAOFactory() throws SQLException
	{
		c=new Connexio();
	}	
	
	public DAOFactory(Connexio c) throws SQLException
	{
		this.c = c;
	}
	/**
	 * Crea i retorna una nova instància d'un DAO específic segons el tipus sol·licitat.
	 *
	 * @param tipus L'enumeració InstanceType que especifica el DAO a crear.
	 * @return Una nova instància de l'objecte DAO corresponent.
	 * @throws SQLException Si ocurreix un error al passar la connexió a la instància DAO.
	 */
	public Object createDaoInstance(InstanceType tipus) throws SQLException
	{
		Object instanciaDAO=null;
		switch(tipus)
		{
		case PRODUCTLINE:
			instanciaDAO= new DAOProductLineImpl(c.getConnection());
			break;
		case PRODUCT:
			instanciaDAO= new DAOProductImpl(c.getConnection());
			break;
		case ORDER:
			instanciaDAO=new DAOComandaImpl(c.getConnection());
			break;
		
		case OFFICE:
			instanciaDAO=new DAOOfficeImpl(c.getConnection());
			break;
		}
			
		return instanciaDAO;
	}
	
	/**
	 * Tanca la connexió a la base de dades que gestiona la factoria.
	 * @throws Exception Si ocurreix un error al tancar la connexió.
	 */
	@Override
	public void close() throws Exception {
		c.getConnection().close();
		
	}

}