package Administrador_Media.Datos.EntidadNegocio;
import java.lang.annotation.Inherited;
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
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idLibro;
    //atributos 
    @Column (nullable = false)
    private int año;
    @Column (nullable = false)
    private String titulo;
    @Column (nullable = false)
    private String autor;
    @Column (nullable = false)
    private String idiomaOriginal;

    //constructor
    public Libro (int año, String titulo, String autor, String idiomaOriginal){
        this.año = año;
        this.titulo = titulo;
        this.autor = autor;
        this.idiomaOriginal = idiomaOriginal;
    }

    //cardinalidad
    @OneToMany(mappedBy = "libro")
    private List<Consumo> consumos;

    //getters y setters
    public long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(long idLibro) {
        this.idLibro = idLibro;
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

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIdiomaOriginal() {
        return idiomaOriginal;
    }
    public void setIdiomaOriginal(String idiomaOriginal) {
        this.idiomaOriginal = idiomaOriginal;
    }
}
