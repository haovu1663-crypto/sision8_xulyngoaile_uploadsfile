package re.sision8_xulyngoaile_uploadsfile.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import re.sision8_xulyngoaile_uploadsfile.entity.Book;
@Repository
public interface IBookRepository extends JpaRepository<Book,Long> {
      boolean existsBookById(Long id);
}
