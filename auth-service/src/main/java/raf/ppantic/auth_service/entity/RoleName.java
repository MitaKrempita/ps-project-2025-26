package raf.ppantic.auth_service.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

public enum RoleName {
    ADMIN,
    GUEST,
    GUIDE
}