package com.example.demo;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Tạo user mới
		User user = new User();
		user.setName("Anh Thiên");
		user.setEmail("thien@example.com");
		userRepository.save(user);

		// Lấy danh sách user
		System.out.println("Danh sách user:");
		userRepository.findAll().forEach(System.out::println);

		// Cập nhật user
		user.setEmail("updated@example.com");
		userRepository.save(user);

		// Xóa user
		userRepository.delete(user);
	}
}
