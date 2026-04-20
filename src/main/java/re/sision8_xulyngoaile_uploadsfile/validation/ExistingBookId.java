package re.sision8_xulyngoaile_uploadsfile.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {ExistingBookIdValidation.class})
public @interface ExistingBookId {
    String message() default "{book id này ko tồn tại}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
