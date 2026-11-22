package library;

public class Book {
    private String title;
    public String author;
    String inventoryNumber;
    protected String shelf;
    private boolean borrowed;
    private static int createdCount = 0;

    public Book(String title, String author) {
        this(title, author, "Без номера");
    }

    Book(String title, String author, String inventoryNumber) {
        this.title = title;
        this.author = author;
        this.inventoryNumber = inventoryNumber;
        this.shelf = "Не назначена";
        this.borrowed = false;
        createdCount++;
    }

    protected Book(String title) {
        this(title, "Неизвестен");
    }

    private Book() {
        this("Демонстрационная книга", "Неизвестен");
    }

    private boolean canBorrow() {
        if (borrowed == false) {
            return true;
        } else {
            return false;
        }
    }

    public boolean borrow() {
        if (canBorrow() == false) {
            return false;
        }
        borrowed = true;
        return true;
    }

    public boolean giveBack() {
        if (borrowed == false) {
            return false;
        }
        borrowed = false;
        return true;
    }

    public String getTitle() {
        return title;
    }

    public void printInfo() {
        String status;
        if (borrowed) {
            status = "Выдана";
        } else {
            status = "Свободна";
        }
        System.out.println(title + ", " + author + ", " + inventoryNumber + ", " + shelf + ", " + status);
    }

    void assignInventoryNumber(String number) {
        this.inventoryNumber = number;
    }

    protected void moveToShelf(String shelf) {
        this.shelf = shelf;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public static Book createDemo() {
        return new Book();
    }
}