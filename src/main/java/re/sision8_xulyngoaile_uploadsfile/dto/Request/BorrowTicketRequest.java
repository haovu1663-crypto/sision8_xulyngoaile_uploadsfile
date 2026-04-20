package re.sision8_xulyngoaile_uploadsfile.dto.Request;

import lombok.Getter;
import lombok.Setter;
import re.sision8_xulyngoaile_uploadsfile.entity.Status;

import java.time.LocalDate;

@Getter
@Setter
public class BorrowTicketRequest {
    private String nameBook;
    private String nameUser;
    private Status status;
    private long bookid;
}
