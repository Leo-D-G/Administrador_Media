package Administrador_Media.Negocio;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import Administrador_Media.Datos.repoConsumo;
import Administrador_Media.Datos.repoVideojuego;

import Administrador_Media.Datos.EntidadNegocio.Consumo;
import Administrador_Media.Datos.EntidadNegocio.Videojuego;

/*
funciones de servicio videojuego:
-Registrar un nuevo videojuego
-Eliminar un videojuego considerando los consumos
-Recuperar todos los videojuegos 
-Buscar un videojuego por ID
-Actualizar datos de un videojuego
-Buscar un videojuego por nombre
todas estas funciones tambien se repetiran en los consumos de los demas tipos de obras (libros y peliculas)
*/

@Service
public class servicioVideojuego {
    
    @Autowired
    private repoConsumo repoConsumo;
    @Autowired
    private repoVideojuego repoVideojuego;


    public Videojuego registrarVideojuego(Videojuego videojuego){

        return repoVideojuego.save(videojuego);
    }

    //Buscar videojuego
    //------------------------------------------------------------------------------------------------------------------
    public Videojuego buscaVideojuegoId(Long idVideojuego){

        return repoVideojuego.findById(idVideojuego).orElseThrow(() -> new IllegalArgumentException("no existe"));
    }

    
    public List <Videojuego> buscaVideojuegoNombre (String nombre){
        //devuelve una lista con las coincidencias con el nombre dado
        return repoVideojuego.findByNombreContainingIgnoreCase(nombre);
    }
    //-------------------------------------------------------------------------------------------------------------------



    public Videojuego actualizarDatos(Long idVideojuego, Videojuego actualizado){

        Videojuego existente = repoVideojuego.findById(idVideojuego).orElseThrow(() -> new IllegalArgumentException("No existe el videojuego"));


        existente.setAño(actualizado.getAño());
        existente.setDirector(actualizado.getDirector());
        existente.setEstudio(actualizado.getEstudio());
        existente.setNombre(actualizado.getNombre());
        
        
        return repoVideojuego.save(existente);
    }

    public List <Videojuego> obtenerTodosVideojuegos(){
        //devuelve lista con todos los objetos de tipo videojuego
        return repoVideojuego.findAll();
    }

    public void eliminarVideojuego(long idVideojuego){

        Videojuego videojuego = repoVideojuego.findById(idVideojuego).orElseThrow(() -> new IllegalArgumentException("No existe el videojuego"));


        if(!repoConsumo.findAllByIdVideojuego(idVideojuego).isEmpty()){
            throw new IllegalArgumentException("No se puede elminar el videojuego ya que tiene consumos asociados");

        }
        repoVideojuego.deleteById(idVideojuego);
    }
    
}
