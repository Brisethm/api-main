package monedas.api.dtos;
import java.time.LocalDate;


public class CambioMonedasDTO {
    private LocalDate desde;
    private LocalDate hasta;
    private String sigla;
    // getters y setters
    public LocalDate getDesde() {
        return desde;
    }
    public void setDesde(LocalDate desde) {
        this.desde = desde;
    }
    public LocalDate getHasta() {
        return hasta;
    }
    public void setHasta(LocalDate hasta) {
        this.hasta = hasta;
    }
    public String getSigla() {
        return sigla;
    }
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
    
}
