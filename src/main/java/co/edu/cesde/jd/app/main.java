package co.edu.cesde.jd.app;

import co.edu.cesde.jd.models.Person;
import co.edu.cesde.jd.models.Students;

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
        person3.getFirstName();

        Person person4 = new Person(1L, "123", "1040877484", "Juan", "López",true );

        Students student1 = new Students(3L, "0104", "71720839", "Maria", "Londoño", true, "01/12/2026");


















    }

}
