package com.rainbowforest.orderservice.redis;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

@Repository
public class CartRedisRepositoryImpl implements CartRedisRepository {

    private final ObjectMapper objectMapper = new ObjectMapper();
    
    // Sử dụng StringRedisTemplate do Spring tự quản lý thay thế hoàn toàn cho Jedis thô
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public void addItemToCart(String key, Object item) {
        try {
            String jsonObject = objectMapper.writeValueAsString(item);
            // Thay thế jedis.sadd() bằng cấu trúc Set của Spring Data Redis
            redisTemplate.opsForSet().add(key, jsonObject);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    @Override
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public Collection<Object> getCart(String key, Class type) {
        Collection<Object> cart = new ArrayList<>();
        
        // Thay thế jedis.smembers()
        Set<String> members = redisTemplate.opsForSet().members(key);
        
        if (members != null) {
            for (String smember : members) {
                try {
                    cart.add(objectMapper.readValue(smember, type));
                } catch (JsonParseException e) {
                    e.printStackTrace();
                } catch (JsonMappingException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return cart;
    }

    @Override
    public void deleteItemFromCart(String key, Object item) {
        try {
            String itemCart = objectMapper.writeValueAsString(item);
            // Thay thế jedis.srem()
            redisTemplate.opsForSet().remove(key, itemCart);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteCart(String key) {
        // Thay thế jedis.del()
        redisTemplate.delete(key);
    }
}