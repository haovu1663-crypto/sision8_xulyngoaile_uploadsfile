package re.sision8_xulyngoaile_uploadsfile.dto.Request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
public class BookRequest {

    @NotNull(message = "ko ")
    private String title;
    @NotNull(message = "ko để trống")
    private String author;
    @Min(value = 0, message = "tối thiểu = 0")
    private Integer stock;
    private MultipartFile coverUrl;
}
