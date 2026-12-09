package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repoLibro extends JpaRepository<Libro, Long> {
    
}
