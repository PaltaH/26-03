package com.videojuegos.demo.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import com.videojuegos.demo.repository.videojuegosRepository;

@Service
public class videojuegoService {
    private final videojuegosRepository repository;

    public videojuegoService (videojuegosRepository repository){
        this.repository = repository;
    }
    public List<String> listar(){
        return repository.obtenerJuego();
    }
    public void agregar(String nombre){
        repository.agregarJuego(nombre);
    }
    public void eliminar(String nombre){
        repository.eliminarJuego(nombre);
    }
    public String modificar(String antiguo, String nuevo){
        repository.modificarJuego(antiguo, nuevo);  
        return "juego modificado";
    }

    public String buscar(String nombre){
        return repository.buscarJuego(nombre);
    }
}
