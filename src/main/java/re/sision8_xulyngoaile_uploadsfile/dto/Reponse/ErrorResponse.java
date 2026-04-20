package re.sision8_xulyngoaile_uploadsfile.dto.Reponse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    //DTO (ErrorResponse): status, message, timestamp.
    private String status;
    private String message;
    private LocalDateTime timestamp;
}
