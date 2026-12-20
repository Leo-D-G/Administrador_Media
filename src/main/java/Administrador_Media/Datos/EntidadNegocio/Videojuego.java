package Administrador_Media.Datos.EntidadNegocio;

import java.util.List;

import javax.annotation.processing.Generated;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Videojuego {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //atributos de nuestra ebtidad de negiocio
    private long idJuego;

    @Column (nullable = false)
    private String nombre;
    @Column (nullable = false)
    private int año;
    @Column (nullable = false)
    private String estudio;
    @Column (nullable = false)
    private String director;


    //constructor
    public Videojuego(String nombre, int año, String estudio, String director) {
        this.nombre = nombre;
        this.año = año;
        this.estudio = estudio;
        this.director = director;
    }

    //cardinalidad
    @OneToMany(mappedBy = "videojuego")
    private List<Consumo> consumos;
    

    //getters y setters
    public long getIdJuego() {
        return idJuego;
    }

    public void setIdJuego(long idJuego) {
        this.idJuego = idJuego;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }
}