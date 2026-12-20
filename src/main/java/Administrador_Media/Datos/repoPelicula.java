package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Pelicula;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;



public interface repoPelicula extends JpaRepository<Pelicula, Long> {
    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
    public Pelicula findByIdPelicula(Long idPelicula);
    //verificar que existe
    Optional <Pelicula> findByTituloPelicula(String titulo);

    //
}
