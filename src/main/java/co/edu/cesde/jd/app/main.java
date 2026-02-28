package co.edu.cesde.jd.app;

import co.edu.cesde.jd.models.Person;

public class main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Person person = new Person();
        Person person2 = new Person();
        Person person3 = new Person();


        person.setFirstName("Juan");
        person.getFirstName();

        person2.setFirstName("Lucia");
        person2.getFirstName();

        person3.setFirstName("Grecia");
        person.getFirstName();

        Person person4 = new Person(1L, "123", "1040877484", "Juan", "López",true );

    }

}
