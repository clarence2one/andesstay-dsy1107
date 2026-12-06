package com.andesstay.ms_andesstay_reservations;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

/**
 * Arranca el contexto con el perfil "test" (H2 en memoria) y con el JwtDecoder mockeado:
 * el test no debe depender de Oracle ni de la metadata OIDC de Azure AD.
 */
@SpringBootTest
@ActiveProfiles("test")
class MsAndesstayReservationsApplicationTests {

	@MockitoBean
	private JwtDecoder jwtDecoder;

	@Test
	void contextLoads() {
	}

}
