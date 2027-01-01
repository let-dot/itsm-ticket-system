package com.roitech.itsm.domain.user.repository;

import com.roitech.itsm.domain.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import java.util.Optional;

/**
 * JpaRepository 대신 Repository를 상속해 필요한 메서드만 연다.
 * (del_yn 조건이 없는 findById, 물리 삭제인 delete가 노출되지 않는다.)
 * 조회 메서드의 delYn에는 "N"을 넘긴다.
 */
public interface UserRepository extends Repository<User, Long> {

    User save(User user);

    Optional<User> findByIdAndDelYn(Long id, String delYn);

    Optional<User> findByLoginIdAndDelYn(String loginId, String delYn);

    Page<User> findAllByDelYn(String delYn, Pageable pageable);

    // 가입 시 중복 검사용. 탈퇴 계정의 재사용도 막아야 하므로 의도적으로 del_yn 조건을 넣지 않는다.
    boolean existsByLoginId(String loginId);

    boolean existsByEmail(String email);
}
