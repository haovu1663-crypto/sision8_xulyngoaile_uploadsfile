package re.sision8_xulyngoaile_uploadsfile.dto.Reponse;

import lombok.Getter;
import lombok.Setter;
import re.sision8_xulyngoaile_uploadsfile.entity.Status;

import java.awt.print.Book;

@Getter
@Setter
public class BorrowTicketResponse {
    private long id;
    private String bookname;
    private String username;
    private Status status;
    private Book book;
}
