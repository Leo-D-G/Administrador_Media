package Administrador_Media.Datos;

import Administrador_Media.Datos.EntidadNegocio.Consumo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface repoConsumo extends JpaRepository<Consumo, Long> {
    
}
