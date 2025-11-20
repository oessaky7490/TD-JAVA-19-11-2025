package app;

import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        LibraryService service = new LibraryService();

        service.addBook(new Book("1", "Java Basics", "Yassine"));
        service.addBook(new Book("2", "POO en Java", "Yassine"));

        service.addMember(new Member("M1", "Oussama", "o@example.com"));
        service.addMember(new Member("M2", "Ikram", "i@example.com"));

        System.out.println("Livres :");
        System.out.println(service.getBooks());

        System.out.println("Membres :");
        System.out.println(service.getMembers());

        System.out.println("Livres de Yassine : " + service.findBooksByAuthor("Yassine"));
    }
}
