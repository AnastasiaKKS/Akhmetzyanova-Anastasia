package app;

import library.Book;
import library.LibraryDesk;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Хоббит", "Толкин");
        Book b2 = new Book("Хоббит", "Толкин");
        Book b3 = LibraryDesk.prepareBook("Остров сокровищ", "Стивенсон", "B-003", "A2");
        Book b4 = Book.createDemo();

        b1.printInfo();
        b2.printInfo();
        b3.printInfo();
        b4.printInfo();
        System.out.println("Всего книг: " + Book.getCreatedCount());

        System.out.println("Выдача b1 (1): " + b1.borrow());
        System.out.println("Выдача b1 (2): " + b1.borrow());

        b1.printInfo();
        b2.printInfo();

        System.out.println("Выдача b2: " + b2.borrow());

        System.out.println("Возврат b1 (1): " + b1.giveBack());
        System.out.println("Возврат b1 (2): " + b1.giveBack());

        b1.printInfo();
        b2.printInfo();

        Book sameBook = b1;
        System.out.println("Выдача sameBook: " + sameBook.borrow());
        System.out.println("Повторная выдача b1: " + b1.borrow());

        System.out.println("Всего книг в конце: " + Book.getCreatedCount());
    }
}