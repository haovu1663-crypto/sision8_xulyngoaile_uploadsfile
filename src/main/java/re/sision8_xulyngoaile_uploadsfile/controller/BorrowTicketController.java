package re.sision8_xulyngoaile_uploadsfile.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BorrowTicketRequest;
import re.sision8_xulyngoaile_uploadsfile.entity.BorrowTicket;
import re.sision8_xulyngoaile_uploadsfile.exception.ResourceNotFoundException;
import re.sision8_xulyngoaile_uploadsfile.service.BorrowService;
import re.sision8_xulyngoaile_uploadsfile.service.BorrowTiketService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/borrowtickets")
public class BorrowTicketController {
    private final BorrowTiketService borrowTiketService;
    @PostMapping
    public ResponseEntity<?> createBorrowTicket(@ModelAttribute BorrowTicketRequest borrowTicketRequest) throws ResourceNotFoundException {
        return new ResponseEntity<>(borrowTiketService.addBorrowTicket(borrowTicketRequest), HttpStatus.CREATED);
    }
}
