package app;

import model.*;

public class App {
    public static void main(String[] args) {
        Zoologico zoo = new Zoologico();


        Animal elefante = new Elefante(1, "Dumbo", 10, "Africano", 5400.5);
        Animal pinguino = new Pinguino(2, "Pingu", 4, "Emperador", 25.3);
        Animal mapache = new Mapache(3, "Rocket", 3, "Norteamericano", 10.2);
        Animal canguro = new Canguro(4, "Kanga", 6, "Rojo", 55.7);
        Animal gato = new Gato(5, "Michi", 2, "Siames", 4.5);


        zoo.agregarAnimal(elefante);
        zoo.agregarAnimal(pinguino);
        zoo.agregarAnimal(mapache);
        zoo.agregarAnimal(canguro);
        zoo.agregarAnimal(gato);

        System.out.println("\n--- Lista de animales ---");
        zoo.mostrarAnimales();

        System.out.println("\n--- Actualizar animal con ID 2 ---");
        zoo.actualizarAnimal(2, "Pinguiñín", 5, "Adelie", 28.0);

        System.out.println("\n--- Eliminar animal con ID 3 ---");
        zoo.eliminarAnimal(3);

        System.out.println("\n--- Lista después de eliminar ---");
        zoo.mostrarAnimales();

        System.out.println("\n--- Todos los animales hacen sonido ---");
        zoo.hacerSonidos();
    }
}

