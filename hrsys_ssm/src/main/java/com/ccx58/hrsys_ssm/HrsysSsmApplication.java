package com.ccx58.hrsys_ssm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ccx58.hrsys_ssm.dao") //扫描dao包
public class HrsysSsmApplication {
    public static void main(String[] args) {
        SpringApplication.run(HrsysSsmApplication.class, args);
    }
}

