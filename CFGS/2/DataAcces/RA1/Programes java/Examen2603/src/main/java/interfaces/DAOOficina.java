package interfaces;

import model.Oficina;

public interface DAOOficina {

    void addOficina(Oficina oficina);

    Oficina getOficina(String codigoOficina);

    void updateTelefonoOficina(String codigoOficina, String nuevoTelefono);
    
    //METODE NO DEMANAT PER L'EXAMEN EXPLICITAMENT PERO USAT PER PODER SEGUIR USANT EL MAIN
    void deleteOficina(String codigoOficina);
}