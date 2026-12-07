package main.java.Administrador_Media.Negocio.EntidadNegocio;
import java.lang.annotation.Inherited;
import java.util.List;

import javax.annotation.processing.Generated;

import jakarta.persistence.Entity;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;



@Entity
public class Pelicula{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idPelicula;
    
    //atributos de la entidad

    private int año;
    private String titulo;
    private String director;
    private String guinoista;

    //constructor 
    public Pelicula (int año, String titulo, String director, String guinoista){
        this.año = año;
        this.titulo = titulo;
        this.director = director;
        this.guinoista = guinoista;
    }

    //cardinalidad
    @OnetoMany(mappedBy = "pelicula")
    private List<consumo> consumos;



    //getters y setters
    public long getIdPelicula() {
        return idPelicula;  
    }

    public void setIdPelicula(long idPelicula) {
        this.idPelicula = idPelicula;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGuinoista() {
        return guinoista;
    }
    public void setGuinoista(String guinoista) {
        this.guinoista = guinoista;
    }
}