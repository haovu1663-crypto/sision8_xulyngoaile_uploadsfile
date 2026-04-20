package re.sision8_xulyngoaile_uploadsfile.service;

import lombok.RequiredArgsConstructor;
import org.apache.catalina.mapper.Mapper;
import org.springframework.stereotype.Service;
import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.Bookresponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.BorrowResponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BorrowCreateDTO;
import re.sision8_xulyngoaile_uploadsfile.entity.Borrow;
import re.sision8_xulyngoaile_uploadsfile.mapper.BorrowMapper;
import re.sision8_xulyngoaile_uploadsfile.respository.BorrowRepository;

@Service
@RequiredArgsConstructor
public class BorrowService {
    private final BorrowRepository borrowRepository;
    public BorrowResponse addBorrow(BorrowCreateDTO borrowCreateDTO) {
        Borrow  borrow = BorrowMapper.mapRequestToEntity(borrowCreateDTO);
       borrowRepository.save(borrow);
       BorrowResponse borrowResponse = BorrowMapper.mapEntitytoRespone(borrow);
       return borrowResponse;
    }
}
