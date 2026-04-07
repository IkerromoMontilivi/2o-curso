package frontend;

import java.util.ArrayList;
import java.util.List;

import dao.DAOHBFactory;
import dao.DAOHBFactory.InstanceType;
import interfaces.DAOCustomer;
import interfaces.DAOOrder;
import interfaces.DAOOrderDetail;
import interfaces.DAOProduct;
import interfaces.DAOProductLine;
import model.Customer;
import model.CustomerAddress;
import model.Order;
import model.OrderDetail;
import model.OrderDetailId;
import model.Product;
import model.ProductLine;

public class Main {

    public static void main(String[] args) {

        DAOHBFactory factory = new DAOHBFactory("ORMMiniatures");

        try {
            DAOProduct daoProduct = (DAOProduct) factory.createDAOInstance(InstanceType.PRODUCT);
            DAOProductLine daoProductLine = (DAOProductLine) factory.createDAOInstance(InstanceType.PRODUCTLINE);
            DAOOrder daoOrder = (DAOOrder) factory.createDAOInstance(InstanceType.ORDER);
            DAOOrderDetail daoOrderDetail = (DAOOrderDetail) factory.createDAOInstance(InstanceType.ORDERDETAIL);
            DAOCustomer daoCustomer = (DAOCustomer) factory.createDAOInstance(InstanceType.CUSTOMER);

            // =================================
            // PRODUCTLINE + PRODUCT
            // =================================
            System.out.println("=================================");
            System.out.println("PRODUCTLINE + PRODUCT");
            System.out.println("=================================");

            ProductLine ships = daoProductLine.FindById("Ships");
            System.out.println("FindById(Ships): " + ships);

            Product pNou = new Product(
                    "SHIPTEST01",
                    "Vaixell inventat",
                    12,
                    "1:18",
                    "Miniatures Inc.",
                    "Vaixell de prova",
                    20.0,
                    35.0
            );

            System.out.println("AddProduct a Ships: " + daoProduct.AddProduct(pNou, ships));
            System.out.println("GetProduct(SHIPTEST01): " + daoProduct.GetProduct("SHIPTEST01"));

            ProductLine plNova = new ProductLine("PATINETS", "PATINETS VINTAGE");
            List<Product> productes = new ArrayList<Product>();

            productes.add(new Product("PATINETS1", "Producte PATINETS 1", 10, "1:18", "Miniatures Inc.", "Desc 1", 10.0, 20.0));
            productes.add(new Product("PATINETS4", "Producte PATINETS 4", 20, "1:18", "Miniatures Inc.", "Desc 4", 15.0, 25.0));
            productes.add(new Product("PATINETS10", "Producte PATINETS 10", 30, "1:18", "Miniatures Inc.", "Desc 10", 20.0, 30.0));
            productes.add(new Product("PATINETS18", "Producte PATINETS 18", 40, "1:18", "Miniatures Inc.", "Desc 18", 25.0, 35.0));
            productes.add(new Product("PATINETS19", "Producte PATINETS 19", 50, "1:18", "Miniatures Inc.", "Desc 19", 30.0, 40.0));

            System.out.println("CreateProductLineWithProducts(PATINETS): "
                    + daoProductLine.CreateProductLineWithProducts(plNova, productes));

            System.out.println("\nGetProductsFromProductLineLazy(Ships):");
            List<Product> lazyShips = daoProduct.GetProductsFromProductLineLazy("Ships");
            if (lazyShips != null) {
                lazyShips.forEach(System.out::println);
            } else {
                System.out.println("null");
            }

            System.out.println("\nGetProductsFromProductLineJoinFetch(PATINETS):");
            List<Product> joinPatinets = daoProduct.GetProductsFromProductLineJoinFetch("PATINETS");
            if (joinPatinets != null) {
                joinPatinets.forEach(System.out::println);
            } else {
                System.out.println("null");
            }

            System.out.println("\nGetProduct(PATINETS18): " + daoProduct.GetProduct("PATINETS18"));
            System.out.println("GetProductLineFromProductCode(PATINETS4): "
                    + daoProduct.GetProductLineFromProductCode("PATINETS4"));
            System.out.println("GetProductCountOfProductLine(Ships): "
                    + daoProduct.GetProductCountOfProductLine("Ships"));

            Product pEliminar = daoProduct.GetProduct("PATINETS10");
            ProductLine plEliminar = daoProductLine.FindById("PATINETS");
            if (pEliminar != null && plEliminar != null) {
                System.out.println("DeleteProduct(ProductLine, Product): "
                        + daoProduct.DeleteProduct(plEliminar, pEliminar));
            }

            System.out.println("DeleteProduct(PATINETS19): " + daoProduct.DeleteProduct("PATINETS19"));

            // =================================
            // ORDER + ORDERDETAIL
            // =================================
            System.out.println("\n=================================");
            System.out.println("ORDER + ORDERDETAIL");
            System.out.println("=================================");

            Order ordre = daoOrder.GetOrder(10100);
            System.out.println("GetOrder(10100): " + ordre);
            System.out.println("IsDeliverable(10100): " + daoOrder.IsDeliverable(10100));
            System.out.println("ChangeStatus(10100, Shipped): " + daoOrder.ChangeStatus(10100, "Shipped"));

            System.out.println("\nGetOrderDetail(10100, S18_1749): "
                    + daoOrderDetail.GetOrderDetail(10100, "S18_1749"));

            System.out.println("GetDetailsFromOrder(10100):");
            List<OrderDetail> details = daoOrderDetail.GetDetailsFromOrder(10100);
            if (details != null) {
                details.forEach(System.out::println);
            } else {
                System.out.println("null");
            }

            OrderDetailId id = new OrderDetailId(10100, "S12_1099");
            OrderDetail odNou = new OrderDetail(id, 3, 90.0, 99);

            System.out.println("InsertOrderDetail(10100, S12_1099): "
                    + daoOrderDetail.InsertOrderDetail(odNou));
            System.out.println("UpdatePriceFromOrderDetail(10100, S12_1099, 99.0): "
                    + daoOrderDetail.UpdatePriceFromOrderDetail(10100, "S12_1099", 99.0));
            System.out.println("DeleteOrderDetail(10100, S12_1099): "
                    + daoOrderDetail.DeleteOrderDetail(10100, "S12_1099"));

            // =================================
            // CUSTOMER
            // =================================
            System.out.println("\n=================================");
            System.out.println("CUSTOMER");
            System.out.println("=================================");

            System.out.println("GetCustomer(103): " + daoCustomer.GetCustomer(103));

            Customer c1 = new Customer(10001, "Customer Prova 1", "Garcia", "Iker", "600111222", 1370, 1200.0);
            CustomerAddress a1 = new CustomerAddress("Carrer Major 1", "Pis 2", "Barcelona", "Catalunya", "Spain", "08001");

            Customer c2 = new Customer(10002, "Customer Prova 2", "Lopez", "Ana", "600333444", 1370, 1500.0);
            CustomerAddress a2 = new CustomerAddress("Avinguda Mar 22", null, "Valencia", "Valencia", "Spain", "46001");

            System.out.println("InsertCustomer(c1): " + daoCustomer.InsertCustomer(c1, a1));
            System.out.println("InsertCustomer(c2): " + daoCustomer.InsertCustomer(c2, a2));

            System.out.println("GetCustomer(10001): " + daoCustomer.GetCustomer(10001));
            System.out.println("GetCustomer(10002): " + daoCustomer.GetCustomer(10002));

            System.out.println("UpdateCustomerContact(10001): "
                    + daoCustomer.UpdateCustomerContact(10001, "Martinez", "Pau"));
            System.out.println("GetCustomer(10001) despues update contact: " + daoCustomer.GetCustomer(10001));

            CustomerAddress novaAdr = new CustomerAddress("Gran Via 100", "Esc A", "Madrid", "Madrid", "Spain", "28001");
            System.out.println("UpdateCustomerAddress(10002): "
                    + daoCustomer.UpdateCustomerAddress(10002, novaAdr));
            System.out.println("GetCustomer(10002) despues update address: " + daoCustomer.GetCustomer(10002));

            System.out.println("DeleteCustomerAddress(10001): " + daoCustomer.DeleteCustomerAddress(10001));
            System.out.println("GetCustomer(10001) despues delete address: " + daoCustomer.GetCustomer(10001));

            System.out.println("DeleteCustomer(10002): " + daoCustomer.DeleteCustomer(10002));
            System.out.println("GetCustomer(10002) despues delete: " + daoCustomer.GetCustomer(10002));

            CustomerAddress adrNova1 = new CustomerAddress("Diagonal 200", null, "Barcelona", "Catalunya", "Spain", "08018");
            System.out.println("Reinsert address a 10001: " + daoCustomer.UpdateCustomerAddress(10001, adrNova1));
            System.out.println("GetCustomer(10001) final: " + daoCustomer.GetCustomer(10001));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                factory.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}