package maquina_snacks;

import java.io.Serializable;

public class Snack implements Serializable{
    private static int contadorSnacks = 0;
    private int idSnacks;
    private String nombre;
    private double precio;

    public Snack(){
        contadorSnacks++;
        this.idSnacks = contadorSnacks;
    }

    public Snack(String nombre, double precio){
        this();
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getIdSnacks() {
        return this.idSnacks;
    }

    public static int getContadorSnacks() {
        return contadorSnacks;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio(){
        return this.precio;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "ID Snack: " + idSnacks + "\n" +
               "Nombre: " + nombre + "\n" +
               "Precio: $" + precio;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Snack)) return false;
        Snack other = (Snack) obj;
        return idSnacks == other.idSnacks && Double.compare(other.precio, precio) == 0 && nombre.equals(other.nombre);
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idSnacks);
    }
    
} //Fin Snack