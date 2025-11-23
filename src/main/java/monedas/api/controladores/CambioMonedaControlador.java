package monedas.api.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import monedas.api.dominio.CambioMoneda;
import monedas.api.servicios.CambioMonedaServicio;

@RestController
@RequestMapping("/api/cambiomonedas")
public class CambioMonedaControlador {

    @Autowired
    private CambioMonedaServicio servicio;

    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public List<CambioMoneda> listar() {
        return servicio.listar();
    }

    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public CambioMoneda agregar(@RequestBody CambioMoneda cambiomoneda) {
        return servicio.agregar(cambiomoneda);
    }

    @RequestMapping(value = "/modificar", method = RequestMethod.PUT)
    public CambioMoneda modificar(@RequestBody CambioMoneda cambiomoneda) {
        return servicio.modificar(cambiomoneda);
    }

    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }

}
