package com.lin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author zhangshuai
 * @version V1.0
 * @Project springBoot_vue
 * @Package com.lin
 * @Description:
 * @Date 2024/7/11 0:56
 */
@SpringBootApplication
@MapperScan("com.lin.mapper")
public class VueModleApplication {
    public static void main(String[] args) {
        SpringApplication.run(VueModleApplication.class, args);
    }
}