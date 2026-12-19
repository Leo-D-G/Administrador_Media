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

    
    /*metodo que valida que todos los campos del registro de una obra no sean nulos
    o con un formato invalido, en el caso de las cadenas, que no sean cadenas de solo espacios en blanco
    y que la fecha no sea de un año futuro */
    private void validarVideojuego (Videojuego videojuego){

        if (videojuego == null){
            throw new IllegalArgumentException("baila tilin");
        }

        if (videojuego.getNombre()== null || videojuego.getNombre().isBlank()){

            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if(videojuego.getAño() <= 0 || videojuego.getAño() > LocalDate.now().getYear()){

            throw new IllegalArgumentException("EL año es invalido");
        }

        if (videojuego.getDirector()==null || videojuego.getDirector().isBlank()){
            throw new IllegalArgumentException("El deirector es un campo necesario");
        }

        if(videojuego.getEstudio() ==null || videojuego.getEstudio().isBlank()){
            throw new IllegalArgumentException("El estudio es invalido ");

        }
    }


    public Videojuego registrarVideojuego(Videojuego videojuego){
        validarVideojuego(videojuego);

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

        validarVideojuego(actualizado);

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
