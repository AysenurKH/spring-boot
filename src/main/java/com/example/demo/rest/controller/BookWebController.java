package com.example.demo.rest.controller;

import com.example.demo.service.BookService;
import com.example.demo.service.repository.model.BookEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/ui/books")
public class BookWebController {

    private final BookService bookService;

    public BookWebController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public String showAllBooks(Model model) {
        //thymeleaf does not see the variable "listOfBooks" we can call this whatever we want
        List<BookEntity> listOfBooksFromDatabase = bookService.getAllBooks();

        /*
        thymeleaf does see the attribute name "listOfBooks" here, what we use here is important because
        later on in an HTML file we can say {listOfBooks.genre}.
        The variable name that we use to store books from the database (line 26) does NOT have to match the
        attribute name in line 34. What thymeleaf uses is the Model attribute name in line 34.
         */
        model.addAttribute("allBooksFromDatabase", listOfBooksFromDatabase);

        /*
        what we return here has nothing to do with the variable in line 26 or the model attribute name in
        line 34. This basically tells spring : find thymeleaf template located at books/lists.html (books is folder)

         */
        return "books/all-books";
    }
}
