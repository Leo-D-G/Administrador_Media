package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Consumo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import Administrador_Media.Datos.EntidadNegocio.Videojuego;
import Administrador_Media.Datos.EntidadNegocio.Pelicula;
import Administrador_Media.Datos.EntidadNegocio.Libro;

public interface repoConsumo extends JpaRepository<Consumo, Long> {
    List<Consumo> findByIdConsumo(long idConsumo);
    List<Videojuego> findByVideojuego(long idVideojuego);
    List<Pelicula> findByPelicula(long idPelicula);
    List<Libro> findByLibro(long idLibro);


}
