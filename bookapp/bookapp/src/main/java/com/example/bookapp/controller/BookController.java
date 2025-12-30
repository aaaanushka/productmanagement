package com.example.bookapp.controller;

        import com.example.bookapp.model.Book;
        import org.springframework.web.bind.annotation.*;

        import java.util.ArrayList;
        import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();
    private int idCounter = 1;

    // POST /books
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }

    // GET /books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // PUT /books/{id}
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book book) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(book.getTitle());
                b.setAuthor(book.getAuthor());
                return b;
            }
        }
        return null;
    }

    // DELETE /books/{id}
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        books.removeIf(b -> b.getId() == id);
        return "Book deleted with id " + id;
    }
}
