package id.gli.dog_api;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.client.RestTemplate;

import id.gli.dog_api.client.DogCeoClient;
import id.gli.dog_api.dto.DogSubBreedAPIResponse;

public class DogCeoClientTest {
	@Mock
	private RestTemplate longTimeoutRestTemplate;

	@InjectMocks
	private DogCeoClient dogService;
	private static final String BASE_PATH_DOG_API = "https://dog.ceo/api";

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this); // Initialize the mocks
	}

	@Test
	void testModifyBreedData() {
		// Setup mock data
		LinkedHashMap<String, String[]> message = new LinkedHashMap<>();
		message.put("sheepdog", new String[] { "english", "indian" });
		message.put("terrier", new String[] { "american", "fox" });
		when(longTimeoutRestTemplate.getForObject(BASE_PATH_DOG_API + "/breed/terrier/american/images",
				DogSubBreedAPIResponse.class))
				.thenReturn(new DogSubBreedAPIResponse(
						Arrays.asList("https://images.dog.ceo/breeds/terrier-american/n02093428_10164.jpg"),
						"success"));

		when(longTimeoutRestTemplate.getForObject(BASE_PATH_DOG_API + "/breed/terrier/fox/images",
				DogSubBreedAPIResponse.class))
				.thenReturn(new DogSubBreedAPIResponse(
						Arrays.asList("https://images.dog.ceo/breeds/terrier-fox/n02095314_1033.jpg"), "success"));
		// Call the method
		LinkedHashMap<String, String[]> result = dogService.modifyBreedData(message);

		// Verify the modified data
		assertNotNull(result);
		assertTrue(result.containsKey("sheepdog-english"));
		assertTrue(result.containsKey("terrier-american"));
		assertArrayEquals(new String[] {}, result.get("sheepdog-indian"));
	}

	@Test
	void testReturnOddImages() {
		// Mock input for the breed "shiba" with even number of images
		List<String> images = new ArrayList<>(Arrays.asList("https://images.dog.ceo/breeds/shiba/kurosuke01.jpg",
				"https://images.dog.ceo/breeds/shiba/mamehiko01.jpg",
				"https://images.dog.ceo/breeds/shiba/mamehiko02.jpg",
				"https://images.dog.ceo/breeds/shiba/mamehiko03.jpg"));
		String breed = "shiba";

		// Call the method
		List<String> result = dogService.returnOddImages(images, breed);

		// Verify the result
		assertNotNull(result);
		assertEquals(3, result.size());
	}
}
