package model;

public class Gato extends Animal {
    public Gato(int id, String nombre, int edad, String raza, double peso) {
        super(id, nombre, edad, raza, peso);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " (Gato) dice: Miau miau");
    }
}
