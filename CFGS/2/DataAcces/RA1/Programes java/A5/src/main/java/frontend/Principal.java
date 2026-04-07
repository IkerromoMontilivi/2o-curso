package frontend;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import INTERFACES.DAOComanda;
import INTERFACES.DAOProduct;
import INTERFACES.DAOProductLine;
import dao.DAOFactory;
import dao.DAOFactory.InstanceType;
import model.Comanda;
import model.OrderDetail;
import model.Product;
import model.ProductLine;

public class Principal {
	public static void main(String[] args) throws Exception {
		
		DAOFactory factoria =new DAOFactory();
		
		DAOProductLine daoPl =(DAOProductLine) factoria.createDaoInstance(InstanceType.PRODUCTLINE);
		DAOProduct daoPr = (DAOProduct) factoria.createDaoInstance(InstanceType.PRODUCT);
		DAOComanda daoC = (DAOComanda) factoria.createDaoInstance(InstanceType.ORDER);
		
		/*
		System.out.println("");
		System.out.println("**********************MOSTREM LA PRODUCT LINE ASSOCIADA AL CODI \"ships\"");
		
		ProductLine barcos = daoPl.getProductLine("ships");
		if(barcos != null) System.out.println(barcos);
		
		System.out.println("");
		System.out.println("**********************MOSTREM L'ARTICLE S72_3212");
		Product unBarco = daoPr.GetProduct("S72_3212");
		if (unBarco != null) System.out.println(unBarco);
		
		System.out.println("");
		System.out.println("**********************ACTUALITZACIO DE PREU DE L'ARTICLE S72_3212");
		System.out.println("PREU ABANS ->"+unBarco.getBuyPrice());
		int filesAfectades=daoPr.UpdateBuyPrice(unBarco.getProductCode(), 20);
		if(filesAfectades ==1) unBarco=daoPr.GetProduct("S72_3212");	
		if (unBarco!=null)
			System.out.println("FILES AFECTADES->"+filesAfectades+"\nPREU DESPRÉS ->"+unBarco.getBuyPrice());
		
		System.out.println("");
		System.out.println("**********************MOSTREM LA COMANDA 10399");
		Comanda unaComanda=daoC.GetComanda(10399);
		if(unaComanda!=null) System.out.println(unaComanda);
		
		System.out.println("");
		System.out.println("**********************MOSTREM TOTS ELS PRODUCTS DE LA PRODUCTLINE \"SHIPS\"");
		List<Product> totsElsBarcos = daoPr.GetProductsByProductLine("SHIPS");
		if(totsElsBarcos != null)
			for (Product p : totsElsBarcos) System.out.println(p);
		
		
		System.out.println("");
		System.out.println("**********************MOSTREM TOTES LES PRODUCTLINES");
		List<ProductLine> list = daoPl.getAllProductLines();
		for (ProductLine productLine : list) {
			System.out.println(productLine);
		}
		
		System.out.println("");
		System.out.println("**ACTUALITZEM ORDERDETAILS PER L'ORDRE 10100");
        unaComanda = daoC.GetComanda(10100);
        if(unaComanda != null) 
        System.out.println("Ara diu el següent:    " + unaComanda);
        List<OrderDetail> od = new ArrayList<OrderDetail>();
        od.add(new OrderDetail("S18_1749", "", 20, 136.0));
        od.add(new OrderDetail("S18_4409", "", 20, 75.46));
        daoC.UpdateOrderDetails(10100, od, unaComanda.getGrandTotal());
        System.out.print("Abans deia el següent: ");
        unaComanda = daoC.GetComanda(10100);
        System.out.print(unaComanda);
        
        System.out.println("");
        System.out.println("");
        System.out.println("**FALLEM AL ACTUALIZAR LA MATEIXA ORDRE");
        od = new ArrayList<OrderDetail>();
        od.add(new OrderDetail("S18_1749", "", 20, 136.0));
        od.add(new OrderDetail("S18_XXXX", "", 20, 75.46));
        daoC.UpdateOrderDetails(10100, od, unaComanda.getGrandTotal());

		factoria.close();
		*/
		
		List<Product> llistaCorrecta = new ArrayList<>();
		llistaCorrecta.add(new Product("P001", "Prod 1", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));
		llistaCorrecta.add(new Product("P002", "Prod 2", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));
		llistaCorrecta.add(new Product("P003", "Prod 3", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));
		llistaCorrecta.add(new Product("P004", "Prod 4", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));

		try {
			daoPr.InsertProducts(llistaCorrecta);
			System.out.println("Apartado 5: Insercio massiva completada amb exit (COMMIT).");
		} catch (SQLException e) {
			System.out.println("Apartado 5: Error inesperat: " + e.getMessage());
		}

		List<Product> llistaFallo = new ArrayList<>();
		llistaFallo.add(new Product("P005", "Prod 5", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));
		llistaFallo.add(new Product("P006", "Prod 6", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));
		llistaFallo.add(new Product("P007", "Prod 7", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));
		llistaFallo.add(new Product("CODI_MESSA_LLARG_PER_A_LA_TAULA_PRODUCTES", "Prod 8", "Desc", "Classic Cars", "1:10", "Vendor A", 10, 10.0, 20.0));

		try {
			daoPr.InsertProducts(llistaFallo);
		} catch (SQLException e) {
			System.out.println("Apartado 6: La transaccio ha fallat com s'esperava (ROLLBACK). No s'ha insertat res.");
		}
		
		List<ProductLine> plCorrecta = new ArrayList<>();
		plCorrecta.add(new ProductLine("scooters", "motos vintage"));
		plCorrecta.add(new ProductLine("submarins", "submarins XL"));
		
		try {
			daoPl.InsertProductLines(plCorrecta);
			System.out.println("ProductLines insertades correctament.");
		} catch (SQLException e) {
			System.out.println("Error en ProductLines: " + e.getMessage());
		}

		factoria.close();
		daoPl.close();
		daoPr.close();
		daoC.close();
	}
	
}
