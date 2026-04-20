package re.sision8_xulyngoaile_uploadsfile.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import re.sision8_xulyngoaile_uploadsfile.respository.IBookRepository;

@RequiredArgsConstructor
public class ExistingBookIdValidation implements ConstraintValidator<ExistingBookId, Long> {
    private final IBookRepository repository;
    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {
        if (value == null) return false;
        return repository.existsById(value);
    }
}
