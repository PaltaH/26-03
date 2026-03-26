package com.videojuegos.demo.repository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
@Repository
public class videojuegosRepository {
    private List<String> juegos = new ArrayList<>();
     public videojuegosRepository(){
        juegos.add("fifa");
        juegos.add("minecraft");
        juegos.add("mario cart");
        juegos.add("mortal combat");
     }

     public List<String> obtenerJuego(){
        return juegos;
     }
     //post
     public void agregarJuego(String nombre){
        juegos.add(nombre);
     }
     public void eliminarJuego(String nombre){
        juegos.remove(nombre);
     }
     public void modificarJuego(String antiguo, String Nuevo){
        int index = juegos.indexOf(antiguo);
        if (index != -1) {
            juegos.set(index, Nuevo);
        }
     }
  public String buscarJuego(String nombre){
   if(juegos.contains(nombre)){
     return nombre;
   }
   return "juego no encontrado";
  }
}
