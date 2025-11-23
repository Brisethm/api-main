package monedas.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.CambioMoneda;
import monedas.api.repositorios.CambioMonedaRepositorio;

@Service
public class CambioMonedaServicio {
    @Autowired
    private CambioMonedaRepositorio repositorio;

    public List <CambioMoneda> listar(){
        return repositorio.findAll();
    }
    public CambioMoneda agregar(CambioMoneda cambiomoneda){
        cambiomoneda.setId(0);
        return repositorio.save(cambiomoneda);
    }
    public CambioMoneda modificar(CambioMoneda cambiomoneda){
        if(repositorio.findById(cambiomoneda.getId()).isPresent()){
            return repositorio.save(cambiomoneda);
        }
        else{
            return null;
        }
    }
    public boolean eliminar(int id){
        try{
            repositorio.deleteById(id);
            return true;
        }catch (Exception ex){
            return false;
        }
    }
}

