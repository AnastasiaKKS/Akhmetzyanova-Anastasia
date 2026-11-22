package library;

public class LibraryDesk {
    public static Book prepareBook(String title, String author, String inventoryNumber, String shelf) {
        Book b = new Book(title, author, inventoryNumber);
        b.moveToShelf(shelf);
        return b;
    }
}