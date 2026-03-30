// Giữ dòng package của bạn
package com.thuvien.backend.controller;

import com.thuvien.backend.dto.ChangePasswordRequest;
import com.thuvien.backend.dto.LoginRequest;
import com.thuvien.backend.dto.RegisterRequest;
import com.thuvien.backend.entity.Role;
import com.thuvien.backend.entity.User;
import com.thuvien.backend.repository.RoleRepository;
import com.thuvien.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/taomau")
    public String taoUserMau() {
        Role quyenUser = roleRepository.findById(2).orElse(null);
        if (quyenUser == null) return "Lỗi: Không tìm thấy quyền USER (ID=2)!";
        if (userRepository.existsByEmail("taomau@gmail.com")) return "Tài khoản mẫu đã được tạo từ trước rồi nhé!";

        User nguoiDungMoi = new User();
        nguoiDungMoi.setEmail("taomau@gmail.com");

        nguoiDungMoi.setPassword(passwordEncoder.encode("123456"));

        nguoiDungMoi.setFullName("Người Dùng Mẫu");
        nguoiDungMoi.setStatus("ACTIVE");
        nguoiDungMoi.setRole(quyenUser);

        userRepository.save(nguoiDungMoi);
        return "Đã tạo thành công User mẫu: taomau@gmail.com với mật khẩu đã mã hóa!";
    }

    @GetMapping("/danhsach")
    public List<User> layDanhSachUser() {
        return userRepository.findAll();
    }

    @PostMapping("/dangky")
    public String dangKyTaikhoan(@RequestBody RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Lỗi: Email này đã được đăng ký, vui lòng dùng email khác!";
        }

        Role quyenUser = roleRepository.findById(2).orElse(null);
        if (quyenUser == null) return "Lỗi hệ thống: Không tìm thấy quyền USER!";

        User nguoiDungMoi = new User();
        nguoiDungMoi.setEmail(request.getEmail());

        nguoiDungMoi.setPassword(passwordEncoder.encode(request.getPassword()));

        nguoiDungMoi.setFullName(request.getFullName());
        nguoiDungMoi.setStatus("ACTIVE");
        nguoiDungMoi.setRole(quyenUser);

        userRepository.save(nguoiDungMoi);
        return "Chúc mừng bạn " + request.getFullName() + " đã đăng ký tài khoản thành công!";
    }
    @PostMapping("/dangnhap")
    public String dangNhapTaikhoan(@RequestBody LoginRequest request) {

        User userTrongDatabase = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (userTrongDatabase == null) {
            return "Lỗi: Email này chưa được đăng ký!";
        }

        boolean matKhauDung = passwordEncoder.matches(request.getPassword(), userTrongDatabase.getPassword());

        if (matKhauDung) {
            return "Đăng nhập thành công! Xin chào " + userTrongDatabase.getFullName();
        } else {
            return "Lỗi: Sai mật khẩu, vui lòng thử lại!";
        }
    }

    @PutMapping("/doimatkhau")
    public String doiMatKhau(@RequestBody ChangePasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) {
            return "Lỗi: Tài khoản không tồn tại!";
        }

        boolean matKhauCuDung = passwordEncoder.matches(request.getOldPassword(), user.getPassword());

        if (!matKhauCuDung) {
            return "Lỗi: Mật khẩu cũ không chính xác. Kẻ gian xê ra!";
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return "Thành công: Mật khẩu của bạn đã được thay đổi an toàn!";
    }
}