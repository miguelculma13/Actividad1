package com.example;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Product producto1 = new Product();
        Product producto2 = new Product();
        producto1.setId("P001");
        producto1.setNombre("Cuaderno");
        producto1.setPrecio(8000);
        producto1.setStock(30);
        producto2.setId("P002");
        producto2.setNombre("Lapicero");
        producto2.setPrecio(3000);
        producto2.setStock(50);
        producto1.setPrecio(8000);
        producto2.setStock(60);
        System.out.println("Nombre producto 1: " + producto1.getNombre());
        System.out.println("Precio producto 1: " + producto1.getPrecio());
        System.out.println("Nombre producto 2: " + producto2.getNombre());
        System.out.println("Stock producto 2: " + producto2.getStock());
        System.out.println(producto1);
        System.out.println(producto2);
    }
}
