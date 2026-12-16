package Administrador_Media.Negocio;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import Administrador_Media.Datos.repoConsumo;
import Administrador_Media.Datos.repoPelicula;

import Administrador_Media.Datos.EntidadNegocio.Consumo;
import Administrador_Media.Datos.EntidadNegocio.Pelicula;


@Service
public class servicioPelicula {
   
    @Autowired
    private repoConsumo repoConsumo;
    @Autowired
    private repoPelicula repoPelicula;

    public Pelicula registrarPelicula (Pelicula pelicula){
        
        return repoPelicula.save(pelicula);
    }

    public Pelicula buscarPeliculaId (Long idPelicula){

        return repoPelicula.findById(idPelicula).orElseThrow(() -> new IllegalArgumentException("no existe"));
    }

    public List <Pelicula> buscaPeliculaTitulo (String titulo){

        return repoPelicula.findByTituloContainingIgnoreCase(titulo);
    }


    public Pelicula actualizarDatos(Long idPelicula, Pelicula actualizada){

        Pelicula existente = repoPelicula.findById(idPelicula).orElseThrow(() -> new IllegalArgumentException("No existe el videojuego"));

        existente.setAño(actualizada.getAño());
        existente.setDirector(actualizada.getDirector());
        existente.setGuinoista(actualizada.getGuinoista());
        existente.setTitulo(actualizada.getTitulo());
        
        return repoPelicula.save(existente);
    }

    public List <Pelicula> obtenerTodasPeliculas(){
        //devuelve lista con todos los objetos de tipo pelicula
        return repoPelicula.findAll();
    }

    public void eliminarPelicula(long idPelicula){

        Pelicula pelicula = repoPelicula.findById(idPelicula).orElseThrow(() -> new IllegalArgumentException("No existe el videojuego"));


        if(!repoConsumo.findAllByIdPelicula(idPelicula).isEmpty()){
            throw new IllegalArgumentException("No se puede elminar la pelicula ya que tiene consumos asociados");

        }
        repoPelicula.deleteById(idPelicula);
    }

}
