package monedas.api.servicios;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.CambioMoneda;
import monedas.api.dominio.Moneda;
import monedas.api.repositorios.CambioMonedaRepositorio;
import monedas.api.repositorios.MonedaRepositorio;
import monedas.api.dtos.CambioMonedaResponseDTO;

@Service
public class MonedaServicio {

    @Autowired
    private MonedaRepositorio repositorio;

    @Autowired
    private CambioMonedaRepositorio repo;

    public List<Moneda> listar() {
        return repositorio.findAll();
    }

    public List<CambioMonedaResponseDTO> listarCambiosPorPeriodo(LocalDate desde, LocalDate hasta, String sigla) {
        List<CambioMoneda> cambios = repo.findByMoneda_SiglaAndFechaBetween(sigla, desde, hasta);

        return cambios.stream()
            .map(c -> new CambioMonedaResponseDTO(c.getMoneda(), c.getFecha(), c.getCambio()))
            .collect(Collectors.toList());
    }

    public Moneda agregar(Moneda moneda) {
        moneda.setId(0);
        return repositorio.save(moneda);
    }

    public Moneda modificar(Moneda moneda) {
        if (repositorio.findById(moneda.getId()).isPresent()) {
            return repositorio.save(moneda);
        } else {
            return null;
        }
    }

    public boolean eliminar(int id) {
        try {
            repositorio.deleteById(id);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
}
