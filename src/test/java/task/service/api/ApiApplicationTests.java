package task.service.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import task.service.api.dtos.CreateTaskRequestDTO;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiApplicationTests {

	@Autowired
	private WebTestClient webTestClient;

	@Test
	void testCreateTaskSuccess() {
		var task = new CreateTaskRequestDTO("Tomar café", "As 8h");

		webTestClient
				.post()
				.uri("/tasks")
				.bodyValue(task)
				.exchange()
				.expectStatus().isCreated()
				.expectBody()
				.jsonPath("$.title").isEqualTo("Tomar café")
				.jsonPath("$.subject").isEqualTo("As 8h")
				.jsonPath("$.completed").isEqualTo(false);
	}

	@Test
	void testCreateTaskFailure() {
		webTestClient
				.post()
				.uri("/tasks")
				.bodyValue(new CreateTaskRequestDTO("", ""))
				.exchange()
				.expectStatus().isBadRequest();
	}
}