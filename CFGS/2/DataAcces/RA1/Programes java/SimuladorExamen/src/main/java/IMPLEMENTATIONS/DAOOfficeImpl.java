package IMPLEMENTATIONS;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;

import INTERFACES.DAOOffice;
import model.Office;
import model.ProductLine;

public class DAOOfficeImpl implements DAOOffice{

	private Connection c;
	private PreparedStatement pGetOffice;
	private CallableStatement cUpdateOffice;
	
	public DAOOfficeImpl(Connection c) throws SQLException{
		this.c = c;
		pGetOffice = c.prepareStatement("SELECT city, postalCode FROM offices WHERE officeCode = ?");
		cUpdateOffice = c.prepareCall("{call update_office_city_postalcode(?, ?, ?)}");
	}
	
	@Override
	public Office GetOffice(String officeCode) throws SQLException {
		pGetOffice.setString(1, officeCode);
		ResultSet rs = pGetOffice.executeQuery();
		
		Office oficina = null;
		
		if(rs.next()) {
			
			String city = rs.getString("city");
			String postalCode = rs.getString("postalCode");
			oficina = new Office(officeCode, city, postalCode);
		}
		rs.close();
		return oficina;
	}

	@Override
	public void close() throws Exception {
		pGetOffice.close();
		cUpdateOffice.close();
		
	}

	@Override
	public int UpdateOffice(Office unaOffice) throws SQLException {
		cUpdateOffice.setString(1, unaOffice.get_officeCode());
		
		String city = unaOffice.get_city();
		
		if(city == null)
			cUpdateOffice.setNull(2, Types.VARCHAR);
		else {
			cUpdateOffice.setString(2, city);
		}
		
		String postalCode = unaOffice.get_postalCode();
		
		if(postalCode == null)
			cUpdateOffice.setNull(3, Types.VARCHAR);
		else {
			cUpdateOffice.setString(3, postalCode);
		}
		
		return cUpdateOffice.executeUpdate();
	}

	@Override
	public boolean UpdateOffices(List<Office> oficines) throws SQLException {
		boolean fet = false;
		try {
			c.setAutoCommit(false);
			for (Office oficina : oficines) {
				int result =  UpdateOffice(oficina);
				if(result == 0) 
					throw new SQLException();
			}
			c.commit();
			fet = true;
		} catch (SQLException e) {
			c.rollback();
			System.out.println("S'ha fet rollback degut a una excepcio " + e.getMessage());
		} finally {
			c.setAutoCommit(true);
		}
		return fet;
	}

}
