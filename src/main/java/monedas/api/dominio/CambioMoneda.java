package monedas.api.dominio;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "cambiomoneda")
public class CambioMoneda {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "secuencia_cambiomoneda")
    @SequenceGenerator(name = "secuencia_cambiomoneda", sequenceName = "secuencia_cambiomoneda", allocationSize = 1)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    @JsonBackReference
    private Moneda moneda;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "cambio")
    private double cambio;

    public CambioMoneda() {
    }

    public CambioMoneda(double cambio, LocalDate fecha, int id, Moneda moneda) {
        this.cambio = cambio;
        this.fecha = fecha;
        this.id = id;
        this.moneda = moneda;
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

    public double getCambio() {
        return cambio;
    }

    public void setCambio(double cambio) {
        this.cambio = cambio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
