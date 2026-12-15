package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Consumo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import Administrador_Media.Datos.EntidadNegocio.Videojuego;
import Administrador_Media.Datos.EntidadNegocio.Pelicula;
import Administrador_Media.Datos.EntidadNegocio.Libro;

public interface repoConsumo extends JpaRepository<Consumo, Long> {
   
   //recuperar por por id 
    List<Consumo> findByIdConsumo(long idConsumo);
    List<Videojuego> findByVideojuego(long idVideojuego);
    List<Pelicula> findByPelicula(long idPelicula);
    List<Libro> findByLibro(long idLibro);

    //recuperar consumos por obra

    List <Consumo> findAllByVideojuego(Videojuego videojuego);
    List <Consumo> findAllByIdVideojuego(long idVideojuego);  
    List <Consumo> findAllByPelicula(Pelicula pelicula);
    List <Consumo> findAllByIdPelicula(long idPelicula);
    List <Consumo> findAllByLibro(Libro libro);
    List <Consumo> findAllByIdLibro(long idLibro);

    //recuperar por fecha 
    List<Consumo> findByFechaInLessThanEqualAndFechaFinGreaterThanEqual(LocalDate inPeriodo, LocalDate finPeriodo);

}
