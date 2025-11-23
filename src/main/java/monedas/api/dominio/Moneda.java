package monedas.api.dominio;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="moneda")
public class Moneda {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO, generator="secuencia_moneda")
    @SequenceGenerator(name="secuencia_moneda",sequenceName="secuencia_moneda",allocationSize=1)
    @Column(name="id")
    private int id;

    @Column(name="moneda", length = 100, unique = true)
    private String nombre;

    @Column(name="sigla", length = 5)
    private String sigla;

    @Column(name="emisor", length = 100)
    private String emisor;

    @Column(name="simbolo", length = 5)
    private String simbolo;

    @OneToMany(mappedBy = "moneda")
    @JsonIgnore
    private List<Pais> paises;

    @OneToMany(mappedBy = "moneda")
    @JsonIgnore
    private List<CambioMoneda> cambios;

    public Moneda() {
    }

    public Moneda(String emisor, int id, String nombre, String sigla, String simbolo) {
        this.emisor = emisor;
        this.id = id;
        this.nombre = nombre;
        this.sigla = sigla;
        this.simbolo = simbolo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSigla() {
        return sigla;
    }

    public String getEmisor() {
        return emisor;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setEmisor(String emisor) {
        this.emisor = emisor;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public List<Pais> getPaises() {
        return paises;
    }

    public void setPaises(List<Pais> paises) {
        this.paises = paises;
    }

    public List<CambioMoneda> getCambios() {
        return cambios;
    }

    public void setCambios(List<CambioMoneda> cambios) {
        this.cambios = cambios;
    }
}
