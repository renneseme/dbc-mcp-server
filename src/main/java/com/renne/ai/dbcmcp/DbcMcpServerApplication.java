package com.renne.ai.dbcmcp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.renne.ai.dbcmcp.mapper")
@SpringBootApplication
public class DbcMcpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DbcMcpServerApplication.class, args);
    }

}
