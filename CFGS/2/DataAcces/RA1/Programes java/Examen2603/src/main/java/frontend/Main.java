package frontend;

import java.util.ArrayList;
import java.util.List;

import dao.DAOFactory;
import dao.DAOFactory.InstanceType;
import interfaces.DAOOficina;
import interfaces.DAOPedido;
import interfaces.DAODetallePedido;
import interfaces.DAOEmpleado;
import model.Cliente;
import model.DetallePedido;
import model.Empleado;
import model.Oficina;

public class Main {

    public static void main(String[] args) {

        try (DAOFactory factory = new DAOFactory("Examen2603")) {

        	//
        	//A
        	//
            DAOOficina daoOficina = (DAOOficina) factory.createDAOInstance(InstanceType.OFICINA);
            

            // 4) crear una oficina amb 3 empleados
            Empleado e1 = new Empleado(1001, "Ana", "Lopez", "Garcia", "x101", "ana@empresa.com", null, null, "Director");
            Empleado e2 = new Empleado(1002, "Marc", "Sanchez", "Ruiz", "x102", "marc@empresa.com", null, null, "Vendedor");
            Empleado e3 = new Empleado(1003, "Laura", "Perez", "Diaz", "x103", "laura@empresa.com", null, null, "Vendedor");

            List<Empleado> empleados = new ArrayList<>();
            empleados.add(e1);
            empleados.add(e2);
            empleados.add(e3);

            Oficina oficina = new Oficina("BCN-99", "Barcelona", "España", "Catalunya", "08001",
                    "934000000", "Calle Mayor 1", "Planta 2", empleados);

            // asignar oficina als empleados
            e1.setOficina(oficina);
            e2.setOficina(oficina);
            e3.setOficina(oficina);


            daoOficina.addOficina(oficina);
            
            // 5) mostrar una oficina a partir d'un código
            Oficina oficinaBuscada = daoOficina.getOficina("BCN-99");
            if (oficinaBuscada != null) {
                System.out.println("Codigo: " + oficinaBuscada.getCodigoOficina());
                System.out.println("Ciudad: " + oficinaBuscada.getCiudad());
                System.out.println("Telefono: " + oficinaBuscada.getTelefono());
            }

            // 6) modificar telefono de una oficina existente
            daoOficina.updateTelefonoOficina("BCN-99", "935555555");

            Oficina oficinaModificada = daoOficina.getOficina("BCN-99");
            if (oficinaModificada != null) {
                System.out.println("Telefono nuevo: " + oficinaModificada.getTelefono());
            }
            daoOficina.deleteOficina("BCN-99");
            
            //
        	//B
        	//
            DAOEmpleado daoEmpleado = (DAOEmpleado) factory.createDAOInstance(InstanceType.EMPLEADO);

            Empleado empleado = daoEmpleado.getEmpleado(5);
            if (empleado != null) {
                System.out.println("Empleado: " + empleado.getCodigoEmpleado() + " - " + empleado.getNombre());
            } else {
                System.out.println("Empleado no trobat");
            }

            Oficina oficina2 = daoEmpleado.getOficinaEmpleado(5);
            if (oficina2 != null) {
                System.out.println("Oficina del empleado: " + oficina2.getCodigoOficina() + " - " + oficina2.getCiudad());
            } else {
                System.out.println("Oficina no trobada");
            }
            
            //
            // C
            //
            DAOPedido daoPedido = (DAOPedido) factory.createDAOInstance(InstanceType.PEDIDO);

            Cliente cliente = daoPedido.getClienteFromPedido(20);

            if (cliente != null) {
                System.out.println("Cliente del pedido:");
                System.out.println("Codi: " + cliente.getCodigoCliente());
                System.out.println("Nom: " + cliente.getNombreCliente());
            } else {
                System.out.println("Cliente no trobat");
            }
            
            //
            // D
            //
            DAODetallePedido daoDetallePedido = (DAODetallePedido) factory.createDAOInstance(InstanceType.DETALLEPEDIDO);

            List<DetallePedido> detalles = daoDetallePedido.getDetallesFromPedido(1);

            if (detalles.isEmpty()) {
                System.out.println("No hi han detalls");
            } else {
                for (DetallePedido d : detalles) {
                    System.out.println("Codi pedido: " + d.getCodigoPedido());
                    System.out.println("Codi producto: " + d.getCodigoProducto());
                    System.out.println("Cantitat: " + d.getCantidad());
                    System.out.println("Preu unitat: " + d.getPrecioUnidad());
                    System.out.println("Numero linea: " + d.getNumeroLinea());
                    System.out.println("--------------------");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}