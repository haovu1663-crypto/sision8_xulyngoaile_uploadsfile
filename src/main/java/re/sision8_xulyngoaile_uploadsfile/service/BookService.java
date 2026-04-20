package re.sision8_xulyngoaile_uploadsfile.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import re.sision8_xulyngoaile_uploadsfile.dto.Reponse.Bookresponse;
import re.sision8_xulyngoaile_uploadsfile.dto.Request.BookRequest;
import re.sision8_xulyngoaile_uploadsfile.entity.Book;
import re.sision8_xulyngoaile_uploadsfile.exception.ResourceNotFoundException;
import re.sision8_xulyngoaile_uploadsfile.mapper.BookMapper;
import re.sision8_xulyngoaile_uploadsfile.respository.IBookRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {
    private final IBookRepository bookRepository;
    private static final String UPLOAD_DIR = "uploads/students/";
    private String saveImage(MultipartFile file) {
        try {
            String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID() + extension;

            Path uploadPath = Paths.get(UPLOAD_DIR);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(newFilename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            return UPLOAD_DIR + newFilename;
        } catch (IOException e) {
            throw new RuntimeException("Không thể lưu ảnh: " + e.getMessage());
        }
    }
    public Bookresponse saveBook(BookRequest  bookRequest) {
        Book book = BookMapper.mapRequestToEntity(bookRequest);
        if (bookRequest.getCoverUrl() != null && !bookRequest.getCoverUrl().isEmpty()) {
            String imageUrl = saveImage(bookRequest.getCoverUrl());
            book.setCoverUrl(imageUrl);

        }
         bookRepository.save(book);
        return BookMapper.mapEntityToRepone(book);
    }
    public Bookresponse updateBook(BookRequest  bookRequest,long id) {
        Book book = BookMapper.mapRequestToEntity(bookRequest);
        book.setId(id);
        if (bookRequest.getCoverUrl() != null && !bookRequest.getCoverUrl().isEmpty()) {
            String imageUrl = saveImage(bookRequest.getCoverUrl());
            book.setCoverUrl(imageUrl);

        }
        bookRepository.save(book);
        return BookMapper.mapEntityToRepone(book);
    }
    public Bookresponse findBookById(long id) throws ResourceNotFoundException {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách"));
        return BookMapper.mapEntityToRepone(book);
    }

}
