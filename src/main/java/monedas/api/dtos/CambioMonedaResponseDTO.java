package monedas.api.dtos;

import java.time.LocalDate;

import monedas.api.dominio.Moneda;

public class CambioMonedaResponseDTO {

    private Moneda moneda;
    private LocalDate fecha;
    private double valor;

    public CambioMonedaResponseDTO(Moneda moneda, LocalDate fecha, double valor) {
        this.moneda = moneda;
        this.fecha = fecha;
        this.valor = valor;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
