package Administrador_Media.Negocio;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import Administrador_Media.Datos.repoConsumo;
import Administrador_Media.Datos.repoVideojuego;
import Administrador_Media.Datos.repoPelicula;
import Administrador_Media.Datos.repoLibro;

import Administrador_Media.Datos.EntidadNegocio.Consumo;

@Service
public class serivicioConsumo {
    
    @Autowired
    private repoConsumo repoConsumo;

    //valida que un consumo solo tenga un tipo de obra asociada 
    private boolean validarObra(Consumo consumo){

        /* Como cada consumo debe de tener obligatoriamente una obra asocuada
        pero no puede tener mas de una, se debe validar esto mismo*/

        int asociada =0;//contador 

        if(consumo.getPelicula() != null){
            asociada++;
        }

        if(consumo.getVideojuego()!= null){
            asociada++;
        }

        if(consumo.getLibro()!= null){
            asociada++;
        }

        /*cuando un consumo esta asociado a una obra, el metodo get mostrara algo 
        diferente a null, por lo que el contador se incrementara, si esta asociado
        con mas de una obra, entonces el contador sera mayor a uno y no regresara true */

        return asociada == 1;

    }

    public Consumo registrarConsumo(Consumo consumo){
        
        /*para registrar el consumo primero debe de validar campos como las fechas que son
        obligatorias y deben de estar en orden, usa el metodo anterior para validar
        que el consumo solo tenga un tipo de obra asociado, despues de validar esto, se puede
        guardar el consumo en el repositorio */
        
        if(consumo == null){
            throw new IllegalArgumentException("El consumo no puede ser nulo");
        }

        if(!validarObra(consumo)){
            throw new IllegalArgumentException("El consumo solo puede estar asociado a un solo tipo de obra");
        }

        if(consumo.getFechaIn() ==null || consumo.getFechaFin() ==null){
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligaorias");
        }

        if(consumo.getFechaIn().isAfter(consumo.getFechaFin())){
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        return repoConsumo.save(consumo);
    }

    public Consumo registrarConsumoVideojuego (Consumo consumo, Long idVideojuego){



        return repoConsumo.save(consumo);
    }

    public Consumo registrarConsumoPelicula (Consumo consumo, Long idPelicula){

        
        
        return repoConsumo.save(consumo);
    }
    public Consumo registrarConsumoLibro (Consumo consumo, Long idLibro){

        
        
        return repoConsumo.save(consumo);
    }


}

