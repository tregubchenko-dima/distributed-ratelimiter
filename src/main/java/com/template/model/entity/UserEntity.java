package com.template.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;


/**
 * Шаблон (пример) сущности
 */
@Getter
@Setter
@Entity(name = "users")
public class UserEntity extends BaseEntity{

    @Column(name = "name")
    private String name;

    @Column(name = "age")
    private Integer age;
}
