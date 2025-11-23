package monedas.api.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import monedas.api.dominio.Moneda;
import monedas.api.servicios.MonedaServicio;
import monedas.api.dtos.CambioMonedasDTO;
import monedas.api.dtos.CambioMonedaResponseDTO;

@RestController
@RequestMapping("/api/monedas")
public class MonedaControlador {

    @Autowired
    private MonedaServicio servicio;

    @GetMapping("/listar")
    public List<Moneda> listar() {
        return servicio.listar();
    }

    @PostMapping("/listarporperiodo")
    public List<CambioMonedaResponseDTO> listarCambiosPorPeriodo(@RequestBody CambioMonedasDTO request) {
        return servicio.listarCambiosPorPeriodo(
            request.getDesde(),
            request.getHasta(),
            request.getSigla()
        );
    }

    @PostMapping("/agregar")
    public Moneda agregar(@RequestBody Moneda moneda) {
        return servicio.agregar(moneda);
    }

    @PutMapping("/modificar")
    public Moneda modificar(@RequestBody Moneda moneda) {
        return servicio.modificar(moneda);
    }

    @DeleteMapping("/eliminar/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
