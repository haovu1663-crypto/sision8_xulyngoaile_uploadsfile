package re.sision8_xulyngoaile_uploadsfile.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter@Setter@AllArgsConstructor
@NoArgsConstructor
public class BorrowTicket {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nameBook;
    private String nameUser;
    private Status status;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    @ManyToOne
    @JoinColumn(name = "bookid")
    private Book book;
}
