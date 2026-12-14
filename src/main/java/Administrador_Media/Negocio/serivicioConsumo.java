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

    //verifica que el consumo sea valido
    private void validarConsumo (Consumo consumo){

        if(consumo == null){
            throw new IllegalArgumentException("El consumo no puede ser nulo");
        }
        
        if(consumo.getFechaIn() ==null || consumo.getFechaFin() ==null){
            throw new IllegalArgumentException("Las fechas de inicio y fin son obligaorias");
        }

        if(consumo.getFechaIn().isAfter(consumo.getFechaFin())){
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }

        //valida el formato de la calificacion
        double calif= consumo.getCalificacion();
        if(calif<0 || calif>10 || calif *10 != Math.round(calif*10)){
            throw new IllegalArgumentException("La calificacion debe de estar entre 0 y 10 y tener un decimal");
        }
    }


    

    public Consumo registrarConsumoVideojuego (Consumo consumo, Long idVideojuego){

        validarConsumo(consumo);

        Videojuego videojuego = repoVideojuego.findById(idVideojuego).orElseThrow(() -> new IllegalArgumentException("Videojuego no encontrado"));


        return repoConsumo.save(consumo);
    }

    public Consumo registrarConsumoPelicula (Consumo consumo, Long idPelicula){

        
        
        return repoConsumo.save(consumo);
    }
    public Consumo registrarConsumoLibro (Consumo consumo, Long idLibro){

        
        
        return repoConsumo.save(consumo);
    }


}

