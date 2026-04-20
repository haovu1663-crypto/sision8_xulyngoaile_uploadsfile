package re.sision8_xulyngoaile_uploadsfile.mapper;

import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.Bookresponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BookRequest;
import re.sision8_xulyngoaile_uploadsfile.entity.Book;

public class BookMapper {
    public static Book mapRequestToEntity(BookRequest bookRequest) {
        Book book = new Book();
        book.setTitle(bookRequest.getTitle());
        book.setAuthor(bookRequest.getAuthor());
        book.setStock(bookRequest.getStock());
        return book;
    }
    public static Bookresponse mapEntityToRepone(Book book) {
        Bookresponse bookresponse = new Bookresponse();
        bookresponse.setTitle(book.getTitle());
        bookresponse.setAuthor(book.getAuthor());
        bookresponse.setStock(book.getStock());
        bookresponse.setCoverUrl(book.getCoverUrl());
        return bookresponse;
    }
}
