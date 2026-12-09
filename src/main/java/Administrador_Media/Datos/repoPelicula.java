package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Pelicula;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface repoPelicula extends JpaRepository<Pelicula, Long> {
    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
    
}
