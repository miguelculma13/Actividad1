package com.example;

public class Product {

    private String id;
    private String nombre;
    private double precio;
    private int stock;

    public Product() {
    }

    public String getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    public int getStock() {
        return this.stock;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String toString() {
        return "Producto [ID: " + this.id + ", Nombre: " + this.nombre + ", Precio: " + this.precio 
        + ", Stock: " + this.stock + "]";
    }
}
