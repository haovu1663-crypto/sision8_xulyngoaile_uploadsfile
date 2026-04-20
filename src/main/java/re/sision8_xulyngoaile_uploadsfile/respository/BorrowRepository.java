package re.sision8_xulyngoaile_uploadsfile.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.Bookresponse;
import re.sision8_xulyngoaile_uploadsfile.entity.Borrow;

import java.awt.print.Book;

@Repository
public interface BorrowRepository extends JpaRepository<Borrow,Long> {

}
