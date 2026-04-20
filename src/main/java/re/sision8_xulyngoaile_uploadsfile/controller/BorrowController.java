package re.sision8_xulyngoaile_uploadsfile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BorrowCreateDTO;
import re.sision8_xulyngoaile_uploadsfile.entity.Borrow;
import re.sision8_xulyngoaile_uploadsfile.service.BorrowService;

@RestController
@RequestMapping("/api/v1/borrow")
@RequiredArgsConstructor
public class BorrowController {
    private final BorrowService borrowService;
    @PostMapping
    public ResponseEntity<?> save(@Valid @ModelAttribute BorrowCreateDTO borrowCreateDTO) {
        return new ResponseEntity<>(borrowService.addBorrow(borrowCreateDTO), HttpStatus.CREATED);
    }
}
