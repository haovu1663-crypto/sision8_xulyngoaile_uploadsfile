package re.sision8_xulyngoaile_uploadsfile.dto.Request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import re.sision8_xulyngoaile_uploadsfile.validation.ExistingBookId;

@Getter
@Setter
public class BorrowCreateDTO {
    @NotNull
    private String userName;
    @ExistingBookId
    private Long bookId;
}
