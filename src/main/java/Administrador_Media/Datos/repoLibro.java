package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Libro;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface repoLibro extends JpaRepository<Libro, Long> {
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    public Libro findByIdLibro(Long idLibro);
    //verificar que existe
    Optional <Libro> findByTituloLibro(String titulo);
}
