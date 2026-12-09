package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;



public interface repoPelicula extends JpaRepository<Pelicula, Long> {
    
}
