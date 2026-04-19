package com.tongyin.infrastructure.config;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Redis配置类。
 * <p>
 * 配置Redis连接和序列化策略。使用FastJson2作为值序列化器，支持多态类型信息的写入与解析；
 * 使用自定义的{@link StringRedisSerializer}处理键的序列化，统一使用UTF-8编码。
 * </p>
 *
 * @author tongyin
 */
@Configuration
public class RedisConfig {

    /**
     * 创建并配置RedisTemplate实例。
     * <p>
     * 设置键使用String序列化器，值使用FastJson2序列化器（带类型信息），
     * 确保存入Redis的对象可以正确地反序列化为原始类型。
     * </p>
     *
     * @param connectionFactory Redis连接工厂，由Spring Boot自动配置
     * @return 配置好序列化策略的RedisTemplate实例
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        FastJson2RedisSerializer<Object> fastJson2RedisSerializer = new FastJson2RedisSerializer<>(Object.class);
        StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();

        template.setKeySerializer(stringRedisSerializer);
        template.setHashKeySerializer(stringRedisSerializer);
        template.setValueSerializer(fastJson2RedisSerializer);
        template.setHashValueSerializer(fastJson2RedisSerializer);
        template.afterPropertiesSet();

        return template;
    }

    /**
     * 自定义String类型Redis序列化器，使用UTF-8编码。
     */
    static class StringRedisSerializer implements RedisSerializer<String> {
        private final Charset charset = StandardCharsets.UTF_8;

        @Override
        public byte[] serialize(String string) throws SerializationException {
            return string == null ? null : string.getBytes(charset);
        }

        @Override
        public String deserialize(byte[] bytes) throws SerializationException {
            return bytes == null ? null : new String(bytes, charset);
        }
    }

    /**
     * 基于FastJson2的Redis序列化器。
     * <p>
     * 序列化时写入类型信息（WriteClassName），反序列化时支持自动类型推断（SupportAutoType），
     * 确保复杂对象在Redis中存储后能够正确还原。
     * </p>
     *
     * @param <T> 序列化目标类型
     */
    static class FastJson2RedisSerializer<T> implements RedisSerializer<T> {
        private static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;
        private final Class<T> clazz;

        public FastJson2RedisSerializer(Class<T> clazz) {
            this.clazz = clazz;
        }

        @Override
        public byte[] serialize(T t) throws SerializationException {
            if (t == null) {
                return new byte[0];
            }
            return JSON.toJSONString(t, JSONWriter.Feature.WriteClassName).getBytes(DEFAULT_CHARSET);
        }

        @Override
        public T deserialize(byte[] bytes) throws SerializationException {
            if (bytes == null || bytes.length == 0) {
                return null;
            }
            String str = new String(bytes, DEFAULT_CHARSET);
            return JSON.parseObject(str, clazz, JSONReader.Feature.SupportAutoType);
        }
    }
}
