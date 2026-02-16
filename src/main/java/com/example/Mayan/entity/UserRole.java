package com.example.Mayan.entity;

import com.example.Mayan.enums.EntityTypeEnum;
import com.example.Mayan.enums.RoleTypeEnum;
import jakarta.persistence.*;

@Entity
@Table(name="user_roles")
public class UserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userRoleId;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private RoleTypeEnum roleType;

    private Long entityId;

    @Enumerated(EnumType.STRING)
    private EntityTypeEnum entityType;

    public UserRole() {
    }

    public UserRole(Long userRoleId, User user, RoleTypeEnum roleType, Long entityId, EntityTypeEnum entityType) {
        this.userRoleId = userRoleId;
        this.user = user;
        this.roleType = roleType;
        this.entityId = entityId;
        this.entityType = entityType;
    }

    public Long getUserRoleId() {
        return userRoleId;
    }

    public void setUserRoleId(Long userRoleId) {
        this.userRoleId = userRoleId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public RoleTypeEnum getRoleType() {
        return roleType;
    }

    public void setRoleType(RoleTypeEnum roleType) {
        this.roleType = roleType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public EntityTypeEnum getEntityType() {
        return entityType;
    }

    public void setEntityType(EntityTypeEnum entityType) {
        this.entityType = entityType;
    }
}
