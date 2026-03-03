package com.example.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;

@SpringBootTest//初始化spring容器
public class redisTest {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Test
    public void test() {
        //让redis中存储一个键值对 StringRedisTemplate
        ValueOperations<String,String> operations = stringRedisTemplate.opsForValue();
        operations.set("username","zhangsan");

        operations.set("id","1",15, TimeUnit.SECONDS);

    }
}
