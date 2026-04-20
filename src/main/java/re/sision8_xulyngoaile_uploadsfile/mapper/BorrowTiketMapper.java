package re.sision8_xulyngoaile_uploadsfile.mapper;

import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.BorrowTicketResponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BorrowTicketRequest;
import re.sision8_xulyngoaile_uploadsfile.entity.BorrowTicket;

public class BorrowTiketMapper {
    public static BorrowTicket mapRequestTontity(BorrowTicketRequest borrowTicketRequest) {
        BorrowTicket borrowTicket = new BorrowTicket();
        borrowTicket.setNameBook(borrowTicketRequest.getNameBook());
        borrowTicket.setNameUser(borrowTicketRequest.getNameUser());
        borrowTicket.setStatus(borrowTicketRequest.getStatus());
        return borrowTicket;
    }
    public static BorrowTicketResponse mapEntityTontityResponse(BorrowTicket borrowTicket) {
        BorrowTicketResponse borrowTicketResponse = new BorrowTicketResponse();
        borrowTicketResponse.setBookname(borrowTicket.getNameBook());
        borrowTicketResponse.setUsername(borrowTicket.getNameUser());
        borrowTicketResponse.setStatus(borrowTicket.getStatus());
        borrowTicketResponse.setId(borrowTicket.getBook().getId());
        return borrowTicketResponse;
    }

}
