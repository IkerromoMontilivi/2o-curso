package frontend;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import INTERFACES.DAOComanda;
import INTERFACES.DAOOffice;
import INTERFACES.DAOProduct;
import INTERFACES.DAOProductLine;
import dao.DAOFactory;
import dao.DAOFactory.InstanceType;
import model.Comanda;
import model.Office;
import model.OrderDetail;
import model.Product;
import model.ProductLine;

public class Principal {
	public static void main(String[] args) throws Exception {
		
		DAOFactory factoria =new DAOFactory();
		
		DAOProductLine daoPl =(DAOProductLine) factoria.createDaoInstance(InstanceType.PRODUCTLINE);
		DAOProduct daoPr = (DAOProduct) factoria.createDaoInstance(InstanceType.PRODUCT);
		DAOComanda daoC = (DAOComanda) factoria.createDaoInstance(InstanceType.ORDER);
		DAOOffice daoO = (DAOOffice) factoria.createDaoInstance(InstanceType.OFFICE);
		
		System.out.println("Part 1");
		System.out.println(daoO.GetOffice("1"));
		System.out.println(daoO.GetOffice("20"));
		System.out.println("");
		
		
		
		System.out.println("Part 2");
		Office oficina2 = new Office("2", null, "17130");
		daoO.UpdateOffice(oficina2);
		System.out.println(daoO.GetOffice("2"));
		
		Office oficina3 = new Office("3", "Girona", "3333");
		daoO.UpdateOffice(oficina3);
		System.out.println(daoO.GetOffice("3"));
		System.out.println("");
		
		
		
		System.out.println("Part 3");
		List<Office> oficines = new ArrayList();
		
		oficines.add(new Office("4", "Blanes", "4444"));
		oficines.add(new Office("5", "Barcelona", "Barna"));
		oficines.add(new Office("100", "Washington", "mec"));
		
		System.out.println("Oficines abans de intentar fer el update");
		System.out.println(daoO.GetOffice("4"));
		System.out.println(daoO.GetOffice("5"));
		System.out.println(daoO.GetOffice("100"));
		
		System.out.println("");
		System.out.println("Nova informacio de les oficines");
		System.out.println(oficines.get(0));
		System.out.println(oficines.get(1));
		System.out.println(oficines.get(2));
		System.out.println("");
		System.out.println("Fer el update");
		daoO.UpdateOffices(oficines);
		
		System.out.println("");
		System.out.println("Oficines despres del update");
		System.out.println(daoO.GetOffice("4"));
		System.out.println(daoO.GetOffice("5"));
		System.out.println(daoO.GetOffice("100"));
		
		factoria.close();
		daoO.close();
		daoPl.close();
		daoPr.close();
		daoC.close();
	}
	
}
