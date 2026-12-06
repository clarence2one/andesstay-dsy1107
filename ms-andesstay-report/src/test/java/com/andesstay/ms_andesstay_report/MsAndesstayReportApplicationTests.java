package com.andesstay.ms_andesstay_report;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

/**
 * El test solo verifica que el contexto arranca con H2 en memoria. Streams y los listeners
 * NO se inician: usarian el mismo application-id/state directory y los mismos consumer
 * groups que la instancia real. El JwtDecoder se mockea para no llamar a Azure AD.
 */
@SpringBootTest(properties = {
        "spring.kafka.streams.auto-startup=false",
        "spring.kafka.listener.auto-startup=false",
        "andesstay.kafka.audit-listener-auto-startup=false"
})
@ActiveProfiles("test")
class MsAndesstayReportApplicationTests {

	@MockitoBean
	private JwtDecoder jwtDecoder;

	@Test
	void contextLoads() {
	}

}
