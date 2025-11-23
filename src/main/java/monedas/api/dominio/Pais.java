package monedas.api.dominio;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pais")
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "pais", length = 50, unique = true)
    private String nombre;

    @Column(name = "codigoalfa2", length = 5)
    private String codigoalfa2;

    @Column(name = "codigoalfa3", length = 5)
    private String codigoalfa3;

    @ManyToOne
    @JoinColumn(name = "idmoneda", referencedColumnName = "id")
    @JsonBackReference
    private Moneda moneda;

    public Pais() {
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigoalfa2() {
        return codigoalfa2;
    }

    public String getCodigoalfa3() {
        return codigoalfa3;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCodigoalfa2(String codigoalfa2) {
        this.codigoalfa2 = codigoalfa2;
    }

    public void setCodigoalfa3(String codigoalfa3) {
        this.codigoalfa3 = codigoalfa3;
    }

    public void setMoneda(Moneda moneda) {
        this.moneda = moneda;
    }

}
