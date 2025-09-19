package model;

public class Mapache extends Animal {
    public Mapache(int id, String nombre, int edad, String raza, double peso) {
        super(id, nombre, edad, raza, peso);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " (Mapache) dice: Grrrr");
    }
}
