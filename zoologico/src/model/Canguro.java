package model;

public class Canguro extends Animal {
    public Canguro(int id, String nombre, int edad, String raza, double peso) {
        super(id, nombre, edad, raza, peso);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " (Canguro) dice: Boing boing ");
    }
}
