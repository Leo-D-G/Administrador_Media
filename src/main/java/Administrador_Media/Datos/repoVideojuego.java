package Administrador_Media.Datos;


import Administrador_Media.Datos.EntidadNegocio.Videojuego;

import org.springframework.data.jpa.repository.JpaRepository;


public interface repoVideojuego extends JpaRepository<Videojuego, Long> {
    
}
