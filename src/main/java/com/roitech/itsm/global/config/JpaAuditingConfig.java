package com.roitech.itsm.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

/**
 * JPA Auditing 활성화 설정.
 * BaseEntity의 @CreatedDate, @CreatedBy 등이 동작하려면 이 설정이 필요하다.
 * (ItsmApplication이 아닌 별도 클래스에 두어야 Controller 단위 테스트 시 충돌이 없다.)
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class JpaAuditingConfig {

    // created_by / updated_by 에 들어갈 "현재 사용자"를 알려주는 Bean.
    // TODO: JWT 인증 구현 후 SecurityContext에서 로그인 사용자 ID를 꺼내도록 교체한다.
    @Bean
    public AuditorAware<String> auditorAware() {
        return () -> Optional.of("SYSTEM");
    }
}
