### Imagine you're creating your own digital library and need a convenient way to store information about each book.

#### - Create a special record class that will represent a "card" for a single book. This card should contain two important details: the book's title and its author's name.

#### - Then, in the main part of your program, create an instance of this card for your favorite book, assigning it any title and author.

#### - Finally, print all the details of this book to the screen to ensure your "card" works correctly.

```java
public class LibraryLauncherApp {
    public static void main(String[] args) {
        // Create a card for your favorite book, filling in both fields
        BookCard favorite = new BookCard("The Master and Margarita", "Mikhail Bulgakov");

        // Print all the book's details to the screen
        System.out.println("Title: " + favorite.title());
        System.out.println("Author: " + favorite.author());
    }
}
```
