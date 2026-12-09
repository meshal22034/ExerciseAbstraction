package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {




        Book b1= new Book("spring",100);
        System.out.println("Book Name " +b1.getName());
        System.out.println("PRICE " + b1.getPrice());
        System.out.println("DISCOUNT " + b1.getDiscount());
        Book b2= new Book("java",105);
        System.out.println("Book Name " +b2.getName());
        System.out.println("PRICE " + b2.getPrice());
        System.out.println("DISCOUNT " + b2.getDiscount());
        Book b3= new Book("CCIE",150);
        System.out.println("Book Name " +b3.getName());
        System.out.println("PRICE " + b3.getPrice());
        System.out.println("DISCOUNT " + b3.getDiscount());

        System.out.println("___________________");

        Movie m1=new Movie("hat",120);
        System.out.println("Movie Name " + m1.getName());
        System.out.println("PRICE " + m1.getPrice());
        System.out.println("DISCOUNT " + m1.getDiscount());

        Movie m2=new Movie("zoz",220);
        System.out.println("Movie Name " + m2.getName());
        System.out.println("PRICE " + m2.getPrice());
        System.out.println("DISCOUNT " + m2.getDiscount());



        Movie m3=new Movie("maz",250);
        System.out.println("Movie Name " + m3.getName());
        System.out.println("PRICE " + m3.getPrice());
        System.out.println("DISCOUNT " + m3.getDiscount());




    }
}