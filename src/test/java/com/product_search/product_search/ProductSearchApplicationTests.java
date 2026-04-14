package com.product_search.product_search;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.product_search.product_search.auth.AppUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@AutoConfigureMockMvc
@SpringBootTest
class ProductSearchApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private AppUserRepository appUserRepository;

	@Test
	void registerLoginAndFetchProfile() throws Exception {
		appUserRepository.deleteAll();

		String registerPayload = """
			{
			  "username": "demo-user",
			  "password": "strong-password-123"
			}
			""";

		mockMvc.perform(post("/api/auth/register")
				.contentType(APPLICATION_JSON)
				.content(registerPayload))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.token").isString())
			.andExpect(jsonPath("$.user.username").value("demo-user"));

		MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
				.contentType(APPLICATION_JSON)
				.content(registerPayload))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.token").isString())
			.andReturn();

		JsonNode loginResponse = objectMapper.readTree(loginResult.getResponse().getContentAsString());
		String token = loginResponse.get("token").asText();

		mockMvc.perform(get("/api/auth/me")
				header("Authorization", "Bearer " + token))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.username").value("demo-user"));
	}

}
