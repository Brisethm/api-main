package monedas.api.repositorios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import monedas.api.dominio.CambioMoneda;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Integer> {

    List<CambioMoneda> findByMoneda_SiglaAndFechaBetween(String sigla, LocalDate desde, LocalDate hasta);
}
