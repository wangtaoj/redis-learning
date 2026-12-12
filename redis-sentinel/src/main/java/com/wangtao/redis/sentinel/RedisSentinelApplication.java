package com.wangtao.redis.sentinel;

import com.wangtao.redis.common.RedisConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

/**
 * @author wangtao
 * Created at 2026-12-05
 */
@Import({RedisConfig.class})
@SpringBootApplication
public class RedisSentinelApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisSentinelApplication.class, args);
    }
}
