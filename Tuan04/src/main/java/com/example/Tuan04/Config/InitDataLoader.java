package com.example.Tuan04.Config;

import com.example.Tuan04.Repository.AccountRepository;
import com.example.Tuan04.Repository.RoleRepository;
import com.example.Tuan04.model.Account;
import com.example.Tuan04.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class InitDataLoader implements CommandLineRunner {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (accountRepository.count() > 0) {
            return; // Đã có dữ liệu, không thêm nữa
        }

        // Tạo Role
        Role roleAdmin = new Role();
        roleAdmin.setName("ROLE_ADMIN");
        roleRepository.save(roleAdmin);

        Role roleUser = new Role();
        roleUser.setName("ROLE_USER");
        roleRepository.save(roleUser);

        // Tạo tài khoản admin
        Account admin = new Account();
        admin.setLogin_name("admin");
        admin.setPassword(passwordEncoder.encode("password"));
        Set<Role> adminRoles = new HashSet<>();
        adminRoles.add(roleAdmin);
        admin.setRoles(adminRoles);
        accountRepository.save(admin);

        // Tạo tài khoản user1
        Account user1 = new Account();
        user1.setLogin_name("user1");
        user1.setPassword(passwordEncoder.encode("password"));
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(roleUser);
        user1.setRoles(userRoles);
        accountRepository.save(user1);

        System.out.println(">>> Đã tự động thêm tài khoản: admin/password, user1/password");
    }
}
