package com.template.service.v2;

import com.template.model.entity.UserEntity;
import com.template.repository.UserRepository;
import com.template.service.v1.RedisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.openapi.template.model.User;
import org.openapi.template.model.UserCreate;
import org.openapi.template.model.UserUpdate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceV2 {

    private final RedisTemplate<String, Object> redisTemplate;
    private final UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll().stream().map(entity -> {
            User user = new User();
            user.setId(entity.getId().toString());
            user.setUsername(entity.getName());
            user.setAge(entity.getAge());
            return user;
        }).toList();
    }

    public User saveUser(UserCreate userCreate) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(userCreate.getUsername());
        userEntity.setAge(userCreate.getAge());

        var savedUserEntity = userRepository.save(userEntity);

        User user = new User();
        user.setId(savedUserEntity.getId().toString());
        user.setUsername(savedUserEntity.getName());
        user.setAge(savedUserEntity.getAge());
        return user;
    }

    public void deleteUser(String userId) {
        userRepository.deleteById(UUID.fromString(userId));
    }

    public User getUser(String userId) {
        User result = (User) redisTemplate.opsForValue().get(userId);
        if (result != null) {
            log.info("Значение получено из кэша");
            return result;
        }
        var userEntity = userRepository.findById(UUID.fromString(userId)).get();

        User user = new User();
        user.setId(userEntity.getId().toString());
        user.setUsername(userEntity.getName());
        user.setAge(userEntity.getAge());

        redisTemplate.opsForValue().set(userId, user);
        return user;
    }

    public User updateUser(String userId, UserUpdate userUpdate) {
        var userForUpdate = userRepository.findById(UUID.fromString(userId)).get();

        userForUpdate.setName(userUpdate.getUsername());
        userForUpdate.setAge(userForUpdate.getAge());

        var updatedUserEntity = userRepository.save(userForUpdate);

        User user = new User();
        user.setId(user.getId().toString());
        user.setUsername(updatedUserEntity.getName());
        user.setAge(updatedUserEntity.getAge());
        return user;
    }
}
