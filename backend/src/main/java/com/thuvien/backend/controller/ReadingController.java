// Giữ dòng package của bạn
package com.thuvien.backend.controller;

import com.thuvien.backend.dto.ReadingRequest;
import com.thuvien.backend.entity.Book;
import com.thuvien.backend.entity.ReadingHistory;
import com.thuvien.backend.entity.User;
import com.thuvien.backend.repository.BookRepository;
import com.thuvien.backend.repository.ReadingHistoryRepository;
import com.thuvien.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/reading")
public class ReadingController {

    @Autowired
    private ReadingHistoryRepository readingRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookRepository bookRepository;

    @PostMapping("/capnhat")
    public String capNhatTienDo(@RequestBody ReadingRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) return "Lỗi: Không tìm thấy người dùng!";

        Book book = bookRepository.findById(request.getBookId()).orElse(null);
        if (book == null) return "Lỗi: Không tìm thấy cuốn sách này!";

        int phanTram = (request.getCurrentPage() * 100) / request.getTotalPages();

        ReadingHistory nhatKy = readingRepository.findByUserAndBook(user, book).orElse(null);

        if (nhatKy == null) {
            nhatKy = new ReadingHistory();
            nhatKy.setUser(user);
            nhatKy.setBook(book);
        }

        nhatKy.setCurrentPage(request.getCurrentPage());
        nhatKy.setProgressPercent(phanTram);
        nhatKy.setLastReadTime(LocalDateTime.now()); 

        readingRepository.save(nhatKy);

        return "Đã lưu tiến độ: Đọc tới trang " + request.getCurrentPage() + " (" + phanTram + "%)";
    }

    @GetMapping("/danhsach")
    public List<ReadingHistory> layLichSuDoc(@RequestParam String email) {

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            return null;
        }

        return readingRepository.findByUser(user);
    }
}