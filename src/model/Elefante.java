package model;

public class Elefante extends Animal {
    public Elefante(int id, String nombre, int edad, String raza, double peso) {
        super(id, nombre, edad, raza, peso);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " (Elefante) dice: Prrrrr ");
    }
}
