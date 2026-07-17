package com.exercicio.transferencia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TransferenciaApplication {
	/**TODO
	 * - flow Usuario
	 * - flow Auth
	 * - get transferencias by user (requires auth)
	 * - ver @enumerated entity transferencia
	 * - tirar duplo wrap na response
	 * - deixar cmd pro tester criar o user ou deixar o endpoint criarUsuario
	 *
	 * * Decioses
	 * - Uso de dto pra request inves de cair direto na entity, lidar com validacoes.
	 * -
	 */
	public static void main(String[] args) {
		SpringApplication.run(TransferenciaApplication.class, args);
	}

}