package re.sision8_xulyngoaile_uploadsfile.dto.Reponse;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Getter
@Setter
public class Bookresponse {

    private String title;

    private String author;

    private Integer stock;
    private String coverUrl;
}
