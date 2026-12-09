package org.example;

public class Movie extends Product {

    private String director;


    public Movie(String name, double price) {
        super(name, price);
        this.director = director;

    }

    public Movie() {

    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }


    @Override
    public double getDiscount() {
        return getPrice() - (getPrice() * 0.6);
    }
}
