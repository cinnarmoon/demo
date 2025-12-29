package com.esf;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// 这一行非常重要！扫描 Mapper 接口所在的包
@MapperScan("com.esf.mapper")
public class EsfApplication {

	public static void main(String[] args) {
		SpringApplication.run(EsfApplication.class, args);
	}
}
