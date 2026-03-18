package org.example;


public class Main {
    public static void main(String[] args) {
        Product product = new Product();

        product.setId(1L);
        product.setTitle("Book");
        product.setPrice(500.0);

        System.out.println("ID: " + product.setId());
        System.out.println("name: " + product.getTitle());
        System.out.println("price: " + product.getPrice() + "rub.");


    }
}