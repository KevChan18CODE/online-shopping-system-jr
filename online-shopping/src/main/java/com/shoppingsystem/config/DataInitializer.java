package com.shoppingsystem.config;

import com.shoppingsystem.entity.Product;
import com.shoppingsystem.entity.Role;
import com.shoppingsystem.entity.User;
import com.shoppingsystem.repository.ProductRepository;
import com.shoppingsystem.repository.RoleRepository;
import com.shoppingsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           RoleRepository roleRepository,
                           ProductRepository productRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // 初始化角色
        if (roleRepository.findByName("ROLE_USER").isEmpty()) {
            roleRepository.save(new Role("ROLE_USER"));
        }

        if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
            roleRepository.save(new Role("ROLE_ADMIN"));
        }

        // 初始化管理员账号
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User("admin", passwordEncoder.encode("admin123"), "admin@example.com");
            admin.setRoles(Collections.singleton(roleRepository.findByName("ROLE_ADMIN").get()));
            userRepository.save(admin);
            System.out.println("Created admin user");
        }

        // 初始化测试商品
        if (productRepository.count() == 0) {

            Product p1 = new Product();
            p1.setName("iPhone 17");
            p1.setPrice(7999.0);
            p1.setStock(10);
            p1.setDescription("苹果最新一代旗舰手机，搭载全新处理器与升级影像系统。");
            p1.setImageUrl("/images/iphone17.jpg");
            p1.setCategory("手机");
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("MacBook Neo");
            p2.setPrice(4599.0);
            p2.setStock(6);
            p2.setDescription("全新 MacBook Neo，性能更强、续航更长，适合开发与设计工作。");
            p2.setImageUrl("/images/macbookneo.jpg");
            p2.setCategory("电脑");
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("AirPods Pro");
            p3.setPrice(1999.0);
            p3.setStock(20);
            p3.setDescription("主动降噪无线耳机，支持空间音频与长续航。");
            p3.setImageUrl("/images/airpodspro.jpg");
            p3.setCategory("耳机");
            productRepository.save(p3);

            Product p4 = new Product();
            p4.setName("无线键盘");
            p4.setPrice(399.0);
            p4.setStock(15);
            p4.setDescription("轻薄无线键盘，静音按键设计，适合办公和学习。");
            p4.setImageUrl("/images/keyboard.jpg");
            p4.setCategory("外设");
            productRepository.save(p4);

            System.out.println("Created test products");
        }
    }
}
