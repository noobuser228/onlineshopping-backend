package org.example;

public abstract class Person extends SuperPerson {
    private  String name = "";
    private int age;

    public  Person(String vipStatus, String  name, int age) {
        super(vipStatus);
        this.name = name;
        this.age = age;
    }

    public  abstract void checkAge(int age);

    public boolean checkBoolean(boolean isTrue) {
        return isTrue;
    }



    public  String  getName() {return name;}

    public  void  setName(String name) {this.name = name;}

    public  int getAge() {return age;}




}
