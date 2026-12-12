package com.wangtao.redis.sentinel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author wangtao
 * Created at 2026-12-05
 */
@SpringBootApplication(scanBasePackages = "com.wangtao.redis")
public class RedisSentinelApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisSentinelApplication.class, args);
    }
}
