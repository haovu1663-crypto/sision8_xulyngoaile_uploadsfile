package re.sision8_xulyngoaile_uploadsfile.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.BorrowTicketResponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BorrowTicketRequest;
import re.sision8_xulyngoaile_uploadsfile.entity.Book;
import re.sision8_xulyngoaile_uploadsfile.entity.BorrowTicket;
import re.sision8_xulyngoaile_uploadsfile.exception.ResourceNotFoundException;
import re.sision8_xulyngoaile_uploadsfile.mapper.BorrowMapper;
import re.sision8_xulyngoaile_uploadsfile.mapper.BorrowTiketMapper;
import re.sision8_xulyngoaile_uploadsfile.respository.IBookRepository;
import re.sision8_xulyngoaile_uploadsfile.respository.IBorrowTicketRepositiry;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BorrowTiketService {
    private final IBorrowTicketRepositiry borrowTicketRepositiry;
    private final IBookRepository bookRepository;
    public BorrowTicketResponse addBorrowTicket(BorrowTicketRequest borrowTicketRequest) throws ResourceNotFoundException {
        BorrowTicket  borrowTicket = new BorrowTicket();
        BorrowTiketMapper.mapRequestTontity(borrowTicketRequest);
        borrowTicket.setBorrowDate(LocalDate.now());
        Book book = bookRepository.findById(borrowTicketRequest.getBookid())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách"));
        borrowTicket.setBook(book);
        borrowTicketRepositiry.save(borrowTicket);
        return BorrowTiketMapper.mapEntityTontityResponse(borrowTicket);
    }
}
