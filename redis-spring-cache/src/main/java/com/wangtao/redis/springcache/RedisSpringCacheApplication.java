package com.wangtao.redis.springcache;

import com.wangtao.redis.common.RedisConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Import;

/**
 * @author wangtao
 * Created at 2022/7/17 14:41
 */
@Import({RedisConfig.class})
@EnableCaching
@SpringBootApplication
public class RedisSpringCacheApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisSpringCacheApplication.class, args);
    }
}
