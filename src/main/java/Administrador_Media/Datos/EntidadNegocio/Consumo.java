package Administrador_Media.Datos.EntidadNegocio;

import java.lang.annotation.Inherited;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Consumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idConsumo;
    //atributos

    @Column(nullable = false)
    private LocalDate fechaIn;
    @Column (nullable = false)
    private LocalDate fechaFin;
    private String plataforma; //(opcional, videojuego)
    @Column (nullable = false)
    private String idioma;
    private String editorial; //(opcional, libro)
    private String reseña; //(opcional)
    private double calificacion; //(opcional)


    //constructor 

    public Consumo(LocalDate fechaIn, LocalDate fechaFin, String plataforma, String idioma, String editorial, String reseña, double calificacion) {
        this.fechaIn = fechaIn;
        this.fechaFin = fechaFin;
        this.plataforma = plataforma;
        this.idioma = idioma;
        this.editorial = editorial;
        this.reseña = reseña;
        this.calificacion = calificacion;
    }

    //cardinalidades
    @ManyToOne
    @JoinColumn(name = "idPelicula")
    private Pelicula pelicula;

    @ManyToOne
    @JoinColumn(name = "idJuego")
    private Videojuego videojuego;

    @ManyToOne
    @JoinColumn(name = "idLibro")
    private Libro libro;

    
    
    
    //getters y setters
    
    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public Videojuego getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(Videojuego videojuego) {
        this.videojuego = videojuego;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    
    
    public long getIdConsumo() {
        return idConsumo;
    }
    public void setIdConsumo(long idConsumo) {
        this.idConsumo = idConsumo;
    }
    public LocalDate getFechaIn() {
        return fechaIn;
    }
    
    public void setFechaIn(LocalDate fechaIn) {
        this.fechaIn = fechaIn;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getReseña() {
        return reseña;
    }

    public void setReseña(String reseña) {
        this.reseña = reseña;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }



}
