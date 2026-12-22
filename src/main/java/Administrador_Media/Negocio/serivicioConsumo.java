package Administrador_Media.Negocio;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import Administrador_Media.Datos.repoConsumo;
import Administrador_Media.Datos.repoVideojuego;
import Administrador_Media.Datos.repoPelicula;
import Administrador_Media.Datos.repoLibro;

import Administrador_Media.Datos.EntidadNegocio.Consumo;
import Administrador_Media.Datos.EntidadNegocio.Videojuego;
import Administrador_Media.Datos.EntidadNegocio.Pelicula;
import Administrador_Media.Datos.EntidadNegocio.Libro;

@Service
public class serivicioConsumo {
    
    @Autowired
    private repoConsumo repoConsumo;
    @Autowired
    private repoVideojuego repoVideojuego;
    @Autowired
    private repoPelicula repoPelicula;
    @Autowired
    private repoLibro repoLibro;


    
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


        if (consumo.getIdioma()== null || consumo.getIdioma().isBlank()){

            throw new IllegalArgumentException("El idioma debe de ser obligatorio");
        }
    }


    //-----------------------------------------------------------------------------------------------------------------------------------------------------------------
    /*Al registrar un consumo con un metodo diferente por tipo de obra, 
    podemos hacer que los demas tipos sean null, de esta forma nos aseguramos que solo tenga un tipo de 
    obra asociada, siendo asi tambien permite agregar varios consumo a una misma obra, sin permitir 
    agregar consumos a otro tipo de obra, en este caso ya no seria necesario el primer metodo 
    ((ValidarObra()) pero igual lo dejo por si las dudas xd */
    public Consumo registrarConsumoVideojuego (Consumo consumo, Long idVideojuego){
        //validamos el consumo primero 
        validarConsumo(consumo);

        /*Para un videojuego, el atributo "plataforma" del consumo ya no es opcional, al estar
        asociado a un videojuego, este atributo debe de ser obligatorio, por eso aqui no se permitira
        el registro si no se llena este campo, y lanzara una excepcion, sin poder registrar el consumo*/
         if(consumo.getPlataforma()== null || consumo.getPlataforma().isBlank()){

            throw new IllegalArgumentException("La plataforma es obligatoria para un videojuego");
         }

        //se busca la obra por id, si no existe lanza excepcion
        Videojuego videojuego = repoVideojuego.findById(idVideojuego).orElseThrow(() -> new IllegalArgumentException("Videojuego no encontrado"));
        
        //los otros tipos de obra se mandan a null
        consumo.setVideojuego(videojuego);
        consumo.setPelicula(null);
        consumo.setLibro(null);

        //se guarda el consumo en la base
        return repoConsumo.save(consumo);
    }

    public Consumo registrarConsumoPelicula (Consumo consumo, Long idPelicula){

        validarConsumo(consumo);


        Pelicula pelicula = repoPelicula.findById(idPelicula).orElseThrow(() -> new IllegalArgumentException(
            "La pelicula no existe."));

        consumo.setVideojuego(null);
        consumo.setPelicula(pelicula);
        consumo.setLibro(null);

        return repoConsumo.save(consumo);
    }


    public Consumo registrarConsumoLibro (Consumo consumo, Long idLibro) {
        validarConsumo(consumo);


        /*en el caso de un consumo asociado a un libro, la editorial no puede ser opcional, pese a que
        sea un campo opcional general, al asociarse a un libro, la editorial es un atributo obligatorio */
        if(consumo.getEditorial()== null || consumo.getEditorial().isBlank()){

            throw new IllegalArgumentException("La editorial es obligatoria");
        }

        Libro libro = repoLibro.findById(idLibro).orElseThrow(() -> new IllegalArgumentException(
            "El libro no existe."));

        consumo.setVideojuego(null);
        consumo.setPelicula(null);
        consumo.setLibro(libro);
        
        return repoConsumo.save(consumo);
    }
    //----------------------------------------------------------------------------------------------------------------------------------------------------

    //-----------------------------------------------------------------------------------------------------------------------------------------------------
    public List <Consumo> obtenerTodosLosConsumos(){
        //solo devolvemos todos los consumos con findAll
        //en este caso devuelve sin importar el tipod e obra
        return repoConsumo.findAll();
    }

    public List <Consumo> obtenerConsumoVideojuegos(long idVideojuego){
        //busca todos los consumos asociados a un videojuego por id
        return  repoConsumo.findAllByIdVideojuego(idVideojuego);
    }

    public List <Consumo> obtenerConsumoPeliculas(long idPelicula){
        return repoConsumo.findAllByIdPelicula(idPelicula);
    }

    public List <Consumo> obtenerConsumoLibros(long idLibro){
        return repoConsumo.findAllByIdLibro(idLibro);
    }
    //-----------------------------------------------------------------------------------------------------------------------------------------------------

    
    //metodo que copie de chat pero no entendi bien para que lo queria 
    public Consumo obtenerConsumoPorId(Long idConsumo) {
        return repoConsumo.findById(idConsumo)
        .orElseThrow(() -> new IllegalArgumentException(
            "El consumo no existe."
        ));
    }


    public List<Consumo> obtenerConsumosPorPeriodo(LocalDate fechaInicio, LocalDate fechaFin) {
        //obtiene el consumo entre ambas fechas 
        return repoConsumo.findByFechaInLessThanEqualAndFechaFinGreaterThanEqual(fechaFin, fechaInicio);
    }

    public void eliminarConsumo(Long idConsumo){
        
        if(!repoConsumo.existsById(idConsumo)){
            throw new IllegalArgumentException("El consumo no existe.");
            //lanza excepcin si no existe 
        }
        //elimina el consumo con el id 
        repoConsumo.deleteById(idConsumo);
    }

    public Consumo actualizarConsumo(Long idConsumo, Consumo datosActualizados){
        
        //valida que exista el consumo 
        Consumo consumoExistente = repoConsumo.findById(idConsumo).orElseThrow(() -> new IllegalArgumentException("El consumo no existe."));
        
        //validamos que el consumo con los nuevos datos sea correcto
        validarConsumo(datosActualizados);

        /*validamos que plataforma o editorial no sean null o existan si el consumo pertenece a un videojuego o un libro
        si el consumo está asociado a un videojuego (primer if/if principal) entonces valida que plataforma no sea null
        o sea una cadena de solo espacios en blanco, de ser asi lanzara una excepcion */
        if(consumoExistente.getVideojuego() != null){

            if(consumoExistente.getPlataforma() == null || consumoExistente.getPlataforma().isBlank()){
                throw new IllegalArgumentException("La plataforma es obligatoria para el consumo de un videojuego");
            }
        }else if(consumoExistente.getLibro() != null){
            /*en este caso es muy similar, pero entra en el else if, si el consumo está asociado a un libro, valida
            que la editorial no sea null o que solo sea una cadena de espacios en blanco en el if anidado */

            if(consumoExistente.getEditorial()== null || consumoExistente.getEditorial().isBlank()){
                //lanza excepcion si el consumo no tiene editorial
                throw new IllegalArgumentException("La editorial es obligatoria para el consumo de un libro");
            }

        }
        

        //al consumo sin actualizar se le inyectan los nuevos datos
        consumoExistente.setFechaIn(datosActualizados.getFechaIn());
        consumoExistente.setFechaFin(datosActualizados.getFechaFin());
        consumoExistente.setCalificacion(datosActualizados.getCalificacion());
        consumoExistente.setPlataforma(datosActualizados.getPlataforma());
        consumoExistente.setIdioma(datosActualizados.getIdioma());
        consumoExistente.setEditorial(datosActualizados.getEditorial());

        return repoConsumo.save(consumoExistente);
    }

}

