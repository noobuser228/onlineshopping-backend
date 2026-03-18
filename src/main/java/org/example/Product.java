public abstract class Product {
    private long id;
    private String title;
    private double price;
}

Product (long id, String title, double price) {
    this.id = id;
    this.title = title;
    this.price = price;
}

public String getTitle() {
    return this.title;
}

public void setTitle(String title) {
    this.title = title;
}

public long getId() {
    return  this.id;
}

public void setId(long id) {
    this.id = id;
}


public double getPrice() {
    return  this.price;
}

public void setPrice(double price) {
    this.price = price;
}

void main() {
}


//TODO:
//СДЕЛАТЬ ОБСТРАКТНЫЙ КЛАСС ПРОДУКТ
//СДЕЛАТЬ ИНКРЕМЕНТ
//
//
//