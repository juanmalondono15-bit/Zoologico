package model;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private String raza;
    private double peso;

    public Animal(int id, String nombre, int edad, String raza, double peso) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.peso = peso;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getRaza() { return raza; }
    public double getPeso() { return peso; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setRaza(String raza) { this.raza = raza; }
    public void setPeso(double peso) { this.peso = peso; }


    public abstract void hacerSonido();

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nombre: " + nombre +
                " | Edad: " + edad + " años" +
                " | Raza: " + raza +
                " | Peso: " + peso + " kg";
    }
}

