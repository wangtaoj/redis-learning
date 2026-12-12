package com.wangtao.redis.common;

import com.wangtao.redis.common.util.RedisSerializerUtils;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.ReadFrom;
import io.lettuce.core.SocketOptions;
import org.springframework.boot.autoconfigure.data.redis.LettuceClientConfigurationBuilderCustomizer;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializer;

import java.time.Duration;

/**
 * @author wangtao
 * Created at 2022/7/30 10:51
 */
@Configuration
public class RedisConfig {

    @Bean
    public <V> RedisTemplate<String, V> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, V> redisTemplate = new RedisTemplate<>();
        RedisSerializer<Object> valueRedisSerializer = RedisSerializerUtils.create();
        redisTemplate.setKeySerializer(RedisSerializer.string());
        redisTemplate.setValueSerializer(valueRedisSerializer);
        redisTemplate.setHashKeySerializer(RedisSerializer.string());
        redisTemplate.setHashValueSerializer(valueRedisSerializer);
        redisTemplate.setConnectionFactory(connectionFactory);
        return redisTemplate;
    }

    @Bean
    public LettuceClientConfigurationBuilderCustomizer lettuceClusterCustomizer(RedisProperties redisProperties) {
        return builder -> {
            if (redisProperties.getSentinel() != null) {
                // 启用 Lettuce 的 MasterReplica 拓扑刷新和哨兵事件监听
                builder.readFrom(ReadFrom.UPSTREAM);
            }
            // 取 Spring Boot已经生成的 ClientOptions（集群下实际是 ClusterClientOptions）
            ClientOptions current = builder.build().getClientOptions().orElse(null);
            if (current == null) {
                return;
            }

            // 在现有 SocketOptions 上复制，保留 spring.data.redis.connect-timeout 生成的连接超时
            SocketOptions socketOptions = current.getSocketOptions().mutate()
                .keepAlive(
                    SocketOptions.KeepAliveOptions.builder()
                        // 开启 SO_KEEPALIVE
                        .enable(true)
                        // 空闲 30 秒后开始探测（默认 2 小时）
                        .idle(Duration.ofSeconds(30))
                        // 探测间隔 10 秒（默认 75 秒）
                        .interval(Duration.ofSeconds(10))
                        // 连续 3 次探测无响应则判定连接断开（默认 9 次）
                        .count(3)
                        .build()
                )
                .tcpUserTimeout(
                    SocketOptions.TcpUserTimeoutOptions.builder()
                        // 开启 TCP_USER_TIMEOUT
                        .enable(true)
                        // 已发送数据 30 秒未被 ACK 就关闭连接（默认 7875 秒）
                        .tcpUserTimeout(Duration.ofSeconds(30))
                        .build()
                )
                .build();

            // mutate 会复制 ClientOptions 的其余属性（timeoutOptions、拓扑刷新等），只替换 socketOptions
            builder.clientOptions(current.mutate()
                .socketOptions(socketOptions)
                .build());
        };
    }
}
