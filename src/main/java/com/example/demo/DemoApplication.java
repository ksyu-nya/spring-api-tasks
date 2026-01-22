package com.example.demo;

import com.example.demo.models.Item;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        try {
            SpringApplication.run(DemoApplication.class, args);
        } catch (Exception e) {
            System.out.println(e);
        }

    }

//    @PostMapping("/items")
//    public String createItem(@RequestBody Item item) {
//        System.out.println("Получен объект: " + item);
//        return "Resp: " + item.getTitle() + " " + item.getDescription() + " " ;
//    }

//    @GetMapping("/hello")
//    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
//
//
//        String url = "jdbc:postgresql://localhost:5432/postgres";
//        String user = "postgres";
//        String password = "postgres";
//
//        try (Connection conn = DriverManager.getConnection(url, user, password);
//             Statement stmt = conn.createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT version()")) {
//
//            if (rs.next()) {
//                System.out.println("✅ PostgreSQL версия: " + rs.getString(1));
//            }
//
//        } catch (Exception e) {
//            System.out.println("❌ Ошибка подключения: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        try (Connection conn = DriverManager.getConnection(url, user, password)) {
//            Statement stmt = conn.createStatement();
//            stmt.executeQuery("INSERT INTO users (username, password, age) VALUES ('maksous', 'password', 10)");
//            conn.commit();
//        } catch (Exception e) {
//            System.out.println("Ошибка: " + e.getMessage());
//        }
//
//        return String.format("Hello %s!", name);
//    }
}
