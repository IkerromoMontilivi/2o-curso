package interfaces;

import model.Empleado;
import model.Oficina;

public interface DAOEmpleado {

    Empleado getEmpleado(int codigoEmpleado);

    Oficina getOficinaEmpleado(int codigoEmpleado);
}