package com.template.repository;


import com.template.model.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Репозиторий для работы с {@link com.template.model.entity.UserEntity}
 */
public interface UserRepository extends JpaRepository<UserEntity, UUID> {
}
