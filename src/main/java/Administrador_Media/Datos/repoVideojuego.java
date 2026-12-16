package Administrador_Media.Datos;


import Administrador_Media.Datos.EntidadNegocio.Videojuego;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface repoVideojuego extends JpaRepository<Videojuego, Long> {
    //encuentra coincidencias de nombre
    List<Videojuego> findByNombreContainingIgnoreCase(String nombre);
    public Videojuego findByIdVideojuego(Long idVideojuego);
    //verificar que existe
    Optional <Videojuego> findByNombreVideojuego(String nombre);

    
}
