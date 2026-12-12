package com.wangtao.redis.sentinel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;

/**
 * @author wangtao
 * Created at 2026-12-05
 */
@RestController
public class RedisController {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @GetMapping("/set")
    public void set() {
        stringRedisTemplate.opsForValue().set("hello", "world");
    }

    @GetMapping("/blpop")
    public String blpop() {
        return stringRedisTemplate.opsForList().leftPop("list", Duration.ofSeconds(5));
    }
}
