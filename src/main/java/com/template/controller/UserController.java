package com.template.controller;

import com.template.service.v1.UserServiceV1;
import com.template.service.v2.UserServiceV2;
import com.template.service.v3.UserServiceV3;
import lombok.RequiredArgsConstructor;
import org.openapi.template.UsersApi;
import org.openapi.template.model.User;
import org.openapi.template.model.UserCreate;
import org.openapi.template.model.UserUpdate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController implements UsersApi {

    private final UserServiceV1 userServiceV1;
    private final UserServiceV2 userServiceV2;
    private final UserServiceV3 userServiceV3;

    @Override
    public ResponseEntity<List<User>> getUsers() {
        return ResponseEntity.ok(userServiceV1.getUsers());
    }

    @Override
    public ResponseEntity<User> saveUser(UserCreate userCreate) {
        return ResponseEntity.ok(userServiceV1.saveUser(userCreate));
    }

    @Override
    public ResponseEntity<Void> deleteUser(String userId) {
        userServiceV1.deleteUser(userId);
        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<User> getUser(String userId) {
        return ResponseEntity.ok(userServiceV3.getUser(userId));
    }

    @Override
    public ResponseEntity<User> updateUser(String userId, UserUpdate userUpdate) {
        return ResponseEntity.ok(userServiceV1.updateUser(userId, userUpdate));
    }
}
