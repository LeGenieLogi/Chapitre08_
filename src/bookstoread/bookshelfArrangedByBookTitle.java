package bookstoread;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class bookshelfArrangedByBookTitle {
    private BookShelf shelf;

    @BeforeEach
    void init() {
        shelf = new BookShelf();
    }

    @Test
    public void bookshelfArrangedByBookTitle() {
        shelf.add("Effective Java", "Code Complete","The Mythical Man-Month" );
        List<String> books = shelf.arrange();
        assertEquals(
                Arrays.asList("Code Complete", "Effective Java", "The Mythical Man-Month"),
                books,
                () -> "Books in a bookshelf should be arranged lexicographically by book title"
        );
    }
    @Test
    void booksInBookShelfAreInInsertionOrderAfterCallingArrange() {
        shelf.add("Effective Java", "Code Complete", "The Mythical Man-Month");
        shelf.arrange();
        List<String> books = shelf.books();
        assertEquals(Arrays.asList("Effective Java", "Code Complete", "The Mythical Man-Month"), books, () -> "Books in bookshelf are in insertion order");
    }


}
