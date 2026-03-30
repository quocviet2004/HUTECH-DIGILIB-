package com.thuvien.backend.controller;

import com.thuvien.backend.entity.Book;
import com.thuvien.backend.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional; 

@RestController
@RequestMapping("/api/books") 
@CrossOrigin("*") 
public class BookController {

   
    @Autowired
    private BookRepository bookRepository;

    
    @PostMapping("/them")
    public ResponseEntity<?> themSachMoi(@RequestBody Book bookMoi) {
        try {
            Book daLuu = bookRepository.save(bookMoi);
            return ResponseEntity.ok(daLuu); 
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Lỗi: " + e.getMessage());
        }
    }

    
    @GetMapping("/danhsach")
    public List<Book> layDanhSachSach() {
        return bookRepository.findAll();
    }

  
    @GetMapping("/{id}")
    public ResponseEntity<?> layChiTietSach(@PathVariable Integer id) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        if (bookOpt.isPresent()) {
            return ResponseEntity.ok(bookOpt.get()); 
        } else {
            return ResponseEntity.notFound().build();
        }
    }

   
    @GetMapping("/timkiem")
    public List<Book> timKiemSach(@RequestParam String tukhoa) {
        return bookRepository.findByTitleContainingIgnoreCase(tukhoa);
    }

    
    @PutMapping("/sua/{id}")
    public String suaThongTinSach(@PathVariable Integer id, @RequestBody Book thongTinMoi) {
        Book sachCu = bookRepository.findById(id).orElse(null);

        if (sachCu == null) {
            return "Lỗi: Không tìm thấy cuốn sách mang ID " + id;
        }


        sachCu.setTitle(thongTinMoi.getTitle());
        sachCu.setAuthor(thongTinMoi.getAuthor());
        sachCu.setStatus(thongTinMoi.getStatus());
        
        sachCu.setCategory(thongTinMoi.getCategory());
        sachCu.setPublishYear(thongTinMoi.getPublishYear());

        bookRepository.save(sachCu);
        return "Đã cập nhật thành công sách ID: " + id;
    }

    
    @DeleteMapping("/xoa/{id}")
    public String xoaSach(@PathVariable Integer id) {
        boolean tonTai = bookRepository.existsById(id);

        if (!tonTai) {
            return "Lỗi: Cuốn sách này không tồn tại, không thể xóa!";
        }

        bookRepository.deleteById(id);
        return "Đã xóa thành công cuốn sách có ID: " + id;
    }

    
    @PostMapping("/{id}/view")
    public String tangLuotXem(@PathVariable Integer id) { 
        Book book = bookRepository.findById(id).orElse(null);

        if (book != null) {
            int viewHienTai = (book.getViewCount() == null) ? 0 : book.getViewCount();

            book.setViewCount(viewHienTai + 1);
            bookRepository.save(book);

            return "Đã tăng 1 lượt xem cho sách: " + book.getTitle();
        }

        return "Lỗi: Không tìm thấy sách để tăng view!";
    }
    
    @PostMapping("/{id}/rate")
    public String danhGiaSach(@PathVariable Integer id, @RequestParam Double star) {
        Book book = bookRepository.findById(id).orElse(null);

        if (book != null) {
            int soNguoiCu = (book.getRatingCount() == null) ? 0 : book.getRatingCount();
            double diemCu = (book.getRating() == null) ? 0.0 : book.getRating();

            double diemMoi = ((diemCu * soNguoiCu) + star) / (soNguoiCu + 1);
            diemMoi = Math.round(diemMoi * 10.0) / 10.0; 

            book.setRatingCount(soNguoiCu + 1);
            book.setRating(diemMoi);
            bookRepository.save(book);

            return "Đánh giá thành công: " + diemMoi + " sao!";
        }

        return "Lỗi: Không tìm thấy sách!";
    }


    @GetMapping("/goi-y")
    public List<Book> laySachGoiY() {
        return bookRepository.findByIsSuggestedTrue();
    }
    @PostMapping("/{id}/toggle-suggest")
    public String toggleSuggest(@PathVariable Integer id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null) {
           
            boolean trangThaiHienTai = (book.getIsSuggested() != null) && book.getIsSuggested();

            
            book.setIsSuggested(!trangThaiHienTai);
            bookRepository.save(book);

            return "Đã cập nhật trạng thái hiển thị Trang Chủ!";
        }
        return "Lỗi: Không tìm thấy sách!";
    }

}