package com.loquesea.peliculas;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final PeliculaRepository repository;

    public PeliculaController(PeliculaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Pelicula> obtenerPeliculas() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pelicula obtenerPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PostMapping
    public Pelicula crearPelicula(@RequestBody Pelicula pelicula) {
        return repository.save(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula editarPelicula(@PathVariable Long id,
                                   @RequestBody Pelicula peliculaActualizada) {

        Pelicula pelicula = repository.findById(id).orElse(null);

        if (pelicula == null) {
            return null;
        }

        pelicula.setTitulo(peliculaActualizada.getTitulo());
        pelicula.setSinopsis(peliculaActualizada.getSinopsis());

        return repository.save(pelicula);
    }

    @DeleteMapping("/{id}")
    public void borrarPelicula(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
