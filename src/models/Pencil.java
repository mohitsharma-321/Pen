package models;

import interfaces.Writtable;

public class Pencil implements Writtable {

    String name;
    String brand;

    @Override
    public void write() {
        //Pencil Implementation
        System.out.println("Pencil Write Implementation ...  ");
    }
}
