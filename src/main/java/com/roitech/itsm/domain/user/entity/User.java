package com.roitech.itsm.domain.user.entity;

import com.roitech.itsm.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * 사용자 계정.
 * 기본 생성자는 JPA가 내부적으로 사용하므로 protected로 막고, 생성은 create(...)로만 한다.
 */
@Getter
@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // UNIQUE는 삭제된 계정에도 적용되므로 탈퇴한 계정의 ID는 재사용할 수 없다.
    @Column(name = "login_id", nullable = false, unique = true, length = 50)
    private String loginId;

    // 반드시 암호화된 값만 저장한다.
    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    // @JdbcTypeCode: MySQL의 ENUM 타입 대신 VARCHAR 컬럼으로 만들기 위해 지정한다.
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "role", nullable = false, length = 20)
    private UserRole role;

    private User(String loginId, String encodedPassword, String name, String email, UserRole role) {
        this.loginId = loginId;
        this.password = encodedPassword;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public static User create(String loginId, String encodedPassword, String name, String email, UserRole role) {
        return new User(loginId, encodedPassword, name, email, role);
    }

    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    public void changeRole(UserRole role) {
        this.role = role;
    }
}
