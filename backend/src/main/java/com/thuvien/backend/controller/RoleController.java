// Dòng này giữ theo máy của bạn nha
package com.thuvien.backend.controller;

import com.thuvien.backend.entity.Role;
import com.thuvien.backend.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/taomau")
    public String taoDuLieuMau() {
        Role admin = new Role();
        admin.setName("ADMIN");

        Role user = new Role();
        user.setName("USER");

        Role contentManager = new Role();
        contentManager.setName("CONTENT_MANAGER");

        roleRepository.save(admin);
        roleRepository.save(user);
        roleRepository.save(contentManager);

        return "Đã tạo 3 quyền (ADMIN, USER, CONTENT_MANAGER) thành công vào Database!";
    }

    @GetMapping("/danhsach")
    public List<Role> layDanhSachQuyen() {
        return roleRepository.findAll();
    }
}