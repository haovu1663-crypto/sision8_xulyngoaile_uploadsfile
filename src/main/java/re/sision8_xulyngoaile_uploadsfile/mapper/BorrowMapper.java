package re.sision8_xulyngoaile_uploadsfile.mapper;

import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.BorrowResponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BorrowCreateDTO;
import re.sision8_xulyngoaile_uploadsfile.entity.Borrow;

public class BorrowMapper {
    public static Borrow mapRequestToEntity(BorrowCreateDTO borrowCreateDTO) {
        Borrow borrow = new Borrow();
        borrow.setUserName(borrowCreateDTO.getUserName());
        borrow.setBookId(borrowCreateDTO.getBookId());
        return borrow;
    }
    public static BorrowResponse mapEntitytoRespone(Borrow borrow) {
        BorrowResponse borrowResponse = new BorrowResponse();
        borrowResponse.setBookId(borrow.getBookId());
        borrowResponse.setUserName(borrow.getUserName());
        borrowResponse.setBookId(borrow.getBookId());
        return borrowResponse;
    }
}
