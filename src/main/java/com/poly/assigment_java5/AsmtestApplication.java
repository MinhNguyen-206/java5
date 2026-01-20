package com.poly.assigment_java5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AsmtestApplication {

    /**
     * Mẹo: Nhấn Ctrl + Click vào đường dẫn bên dưới để mở trình duyệt:
     * LOCAL URL: http://localhost:8080/home
     */
    public static void main(String[] args) {
        SpringApplication.run(AsmtestApplication.class, args);


        System.out.println("---------------------------------------");
        System.out.println("Truy cập tại: http://localhost:8080/home");
        System.out.println("---------------------------------------");
    }
}