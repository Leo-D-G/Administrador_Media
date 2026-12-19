package Administrador_Media.Negocio;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import Administrador_Media.Datos.repoConsumo;
import Administrador_Media.Datos.repoLibro;
import Administrador_Media.Datos.repoVideojuego;
import Administrador_Media.Datos.EntidadNegocio.Consumo;
import Administrador_Media.Datos.EntidadNegocio.Libro;
import Administrador_Media.Datos.EntidadNegocio.Videojuego;

@Service
public class servicioLibro {
    
    @Autowired
    private repoConsumo repoConsumo;
    @Autowired
    private repoLibro repoLibro;

    private void validarLibro (Libro libro){
        if (libro == null){
            throw new IllegalArgumentException("el libro no existe");
        }

        if (libro.getTitulo()== null || libro.getTitulo().isBlank()){

            throw new IllegalArgumentException("El titulo es obligatorio");
        }

        if(libro.getAño() <= 0 || libro.getAño() > LocalDate.now().getYear()){

            throw new IllegalArgumentException("EL año es invalido");
        }

        if (libro.getAutor()==null || libro.getAutor().isBlank()){
            throw new IllegalArgumentException("El autor es un campo necesario");
        }

        if(libro.getIdiomaOriginal() ==null || libro.getIdiomaOriginal().isBlank()){
            throw new IllegalArgumentException("El idioma es necesario ");

        }
    }


    public Libro registrarLibro(Libro libro){
        validarLibro(libro);

        return repoLibro.save(libro);
    }

    public Libro buscaLibroId(Long idLibro){

        return repoLibro.findById(idLibro).orElseThrow(() -> new IllegalArgumentException("no existe"));
    }

    public List <Libro> buscaLibroTitulo (String titulo){
        
        return repoLibro.findByTituloContainingIgnoreCase(titulo);
    }

    public Libro actualizarDatos(Long idLibro, Libro actualizado){

        Libro existente = repoLibro.findById(idLibro).orElseThrow(() -> new IllegalArgumentException("No existe el videojuego"));

        validarLibro(actualizado);

        existente.setAño(actualizado.getAño());
        existente.setAutor(actualizado.getAutor());
        existente.setIdiomaOriginal(actualizado.getIdiomaOriginal());
        existente.setTitulo(actualizado.getTitulo());
        
        return repoLibro.save(existente);
    }

    public List <Libro> obtenerTodosLibro(){
        
        return repoLibro.findAll();
    }

    public void eliminarLibro(long idLibro){

        Libro libro = repoLibro.findById(idLibro).orElseThrow(() -> new IllegalArgumentException("No existe el libro"));


        if(!repoConsumo.findAllByIdLibro(idLibro).isEmpty()){
            throw new IllegalArgumentException("No se puede elminar el libro ya que tiene consumos asociados");

        }
        repoLibro.deleteById(idLibro);
    }
}
