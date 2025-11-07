package com.contact;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication
@MapperScan("com.contact.mapper") // 扫描Mapper接口包
public class ContactBookApplication {
    public static void main(String[] args) {
        SpringApplication.run(ContactBookApplication.class, args);
    }
}