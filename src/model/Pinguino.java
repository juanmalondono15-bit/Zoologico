package model;

public class Pinguino extends Animal {
    public Pinguino(int id, String nombre, int edad, String raza, double peso) {
        super(id, nombre, edad, raza, peso);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " (Pingüino) dice: Cuack cuack");
    }
}

