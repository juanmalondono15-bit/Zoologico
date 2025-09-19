package model;

import java.util.ArrayList;

public class Zoologico {
    private ArrayList<Animal> animales;

    public Zoologico() {
        animales = new ArrayList<>();
    }

    // CREATE
    public void agregarAnimal(Animal animal) {
        animales.add(animal);
        System.out.println("Animal agregado: " + animal.getNombre());
    }

    // READ
    public void mostrarAnimales() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales en el zoológico.");
        } else {
            for (Animal a : animales) {
                System.out.println(a);
            }
        }
    }

    // UPDATE
    public void actualizarAnimal(int id, String nuevoNombre, int nuevaEdad, String nuevaRaza, double nuevoPeso) {
        for (Animal a : animales) {
            if (a.getId() == id) {
                a.setNombre(nuevoNombre);
                a.setEdad(nuevaEdad);
                a.setRaza(nuevaRaza);
                a.setPeso(nuevoPeso);
                System.out.println("Animal actualizado: " + a.getNombre());
                return;
            }
        }
        System.out.println("Animal con ID " + id + " no encontrado.");
    }


    public void eliminarAnimal(int id) {
        boolean eliminado = animales.removeIf(a -> a.getId() == id);
        if (eliminado) {
            System.out.println("Animal eliminado con ID: " + id);
        } else {
            System.out.println("No se encontró un animal con ID: " + id);
        }
    }


    public void hacerSonidos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales para hacer sonidos.");
        } else {
            for (Animal a : animales) {
                a.hacerSonido();
            }
        }
    }
}
