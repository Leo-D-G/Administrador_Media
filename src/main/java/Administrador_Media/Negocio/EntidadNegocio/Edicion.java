package main.java.Administrador_Media.Negocio.EntidadNegocio;
import java.lang.annotation.Inherited;
import java.util.List;

import javax.annotation.processing.Generated;

import jakarta.persistence.Entity;

import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Edicion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idEdicion;
    //atributos 
    private int añoEdicion;
    private String idioma;
    private String cambios;
    private String ISBN;

    //constructor
    public Edicion (int añoEdicion, String idioma, String cambios){
        this.añoEdicion = añoEdicion;
        this.idioma = idioma;
        this.cambios = cambios;
        this.ISBN = ISBN;
    }

    //getters y setters
    public long getIdEdicion() {
        return idEdicion;
    }

    public void setIdEdicion(long idEdicion) {
        this.idEdicion = idEdicion;
    }


    public int getAñoEdicion() {
        return añoEdicion;
    }

    public void setAñoEdicion(int añoEdicion) {
        this.añoEdicion = añoEdicion;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getCambios() {
        return cambios;
    }

    public void setCambios(String cambios) {
        this.cambios = cambios;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

   
}
