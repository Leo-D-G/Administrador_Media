package Administrador_Media.Negocio;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import Administrador_Media.Datos.repoConsumo;

@Service
public class serivicioConsumo {
    
    @Autowired
    private repoConsumo repoConsumo;

}
