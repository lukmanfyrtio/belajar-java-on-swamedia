package id.gli.dog_api.client;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import id.gli.dog_api.dto.DogAPIResponse;
import id.gli.dog_api.dto.DogSubBreedAPIResponse;
import id.gli.dog_api.exception.DogBreedApiException;
import id.gli.dog_api.model.DogBreed;
import id.gli.dog_api.model.DogImage;
import id.gli.dog_api.model.SubBreed;
import id.gli.dog_api.repository.DogBreedRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;

@Component
public class DogCeoClient {

	private static final Logger logger = LoggerFactory.getLogger(DogCeoClient.class);

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	@Qualifier(value = "longTimeoutRestTemplate")
	private RestTemplate longTimeoutRestTemplate;

	@Autowired
	@Qualifier(value = "shortTimeoutRestTemplate")
	private RestTemplate shortTimeoutRestTemplate;

	private static final String BASE_PATH_DOG_API = "https://dog.ceo/api";

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	private DogBreedRepository dogBreedRepository;

	@Async
	@Transactional
	public void fetchAndSaveBreeds() {

		try {
			// Fetch data from the API
			LinkedHashMap<String, String[]> breedNamesAndSubBreeds = getAllBreeds();

			if (!breedNamesAndSubBreeds.isEmpty()) {

				Map<String, DogBreed> existingBreeds = dogBreedRepository.findAll().stream()
						.collect(Collectors.toMap(DogBreed::getName, Function.identity()));

				for (Map.Entry<String, String[]> entry : breedNamesAndSubBreeds.entrySet()) {
					String breedName = entry.getKey();
					String[] subBreeds = entry.getValue();

					DogBreed dogBreed = existingBreeds.getOrDefault(breedName, new DogBreed(breedName));

					// Ensure sub-breeds are added only if they don't already exist
					if (subBreeds.length != 0 && subBreeds != null) {
						for (String subBreedName : subBreeds) {
							if (dogBreed.getSubBreeds().stream()
									.noneMatch(existingSub -> existingSub.getName().equals(subBreedName))) {
								SubBreed subBreed = new SubBreed();
								subBreed.setName(subBreedName);
								subBreed.setDogBreed(dogBreed);
								dogBreed.addSubBreed(subBreed);

								List<String> images = getAllSubBreedImages(dogBreed.getName(), subBreedName);
								List<DogImage> dogImages = images.stream().map(imageUrl -> {
									DogImage dogImage = new DogImage();
									dogImage.setImageUrl(imageUrl);
									dogImage.setSubBreed(subBreed);
									return dogImage;
								}).collect(Collectors.toList());
								subBreed.setImages(dogImages);
							}
						}
					}

					dogBreedRepository.save(dogBreed);
				}
			} else {
				throw new DogBreedApiException("Failed to fetch or invalid response from the API.");
			}
			System.out.println("Initializing data done");
		} catch (RestClientException e) {
			throw new DogBreedApiException("Error fetching dog breeds from the Dog API: " + e.getMessage(), e);
		} catch (Exception e) {
			throw new DogBreedApiException(
					"Unexpected error occurred while fetching and saving dog breeds: " + e.getMessage(), e);
		}
	}

	public LinkedHashMap<String, String[]> getAllBreedsFormmatedResponse() {
		LinkedHashMap<String, String[]> message = getAllBreeds();
		return modifyBreedData(message);
	}

	@CircuitBreaker(name = "dogService", fallbackMethod = "fallbackGetAllBreeds")
	public LinkedHashMap<String, String[]> getAllBreeds() {
		String url = BASE_PATH_DOG_API + "/breeds/list/all";
		DogAPIResponse apiResponse = longTimeoutRestTemplate.getForObject(url, DogAPIResponse.class);
		LinkedHashMap<String, String[]> message = apiResponse.getMessage();
		return message;
	}

	@CircuitBreaker(name = "dogService", fallbackMethod = "fallbackGetAllSubBreeds")
	public List<String> getAllSubBreeds(String breedName) {
		String url = BASE_PATH_DOG_API + "/breed/" + breedName + "/list";
		DogSubBreedAPIResponse apiResponse = longTimeoutRestTemplate.getForObject(url, DogSubBreedAPIResponse.class);
		return apiResponse.getMessage();
	}

	@CircuitBreaker(name = "dogService", fallbackMethod = "fallbackGetAllBreedImages")
	public List<String> getAllBreedImages(String breedName) {
		String url = BASE_PATH_DOG_API + "/breed/" + breedName + "/images";
		DogSubBreedAPIResponse apiResponse = longTimeoutRestTemplate.getForObject(url, DogSubBreedAPIResponse.class);
		return returnOddImages(apiResponse.getMessage(), breedName);
	}

	@CircuitBreaker(name = "dogService", fallbackMethod = "fallbackGetAllSubBreedImages")
	public List<String> getAllSubBreedImages(String breedName, String subBreedName) {
		String url = BASE_PATH_DOG_API + "/breed/" + breedName + "/" + subBreedName + "/images";
		DogSubBreedAPIResponse apiResponse = longTimeoutRestTemplate.getForObject(url, DogSubBreedAPIResponse.class);
		return returnOddImages(apiResponse.getMessage(), breedName);
	}

	public LinkedHashMap<String, String[]> modifyBreedData(LinkedHashMap<String, String[]> message) {
		LinkedHashMap<String, String[]> formattedMessage = new LinkedHashMap<>();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		for (Map.Entry<String, String[]> entry : message.entrySet()) {
			String breed = entry.getKey();
			String[] subBreeds = entry.getValue();

			// If the breed is sheep dog, combine parent breed with sub-breeds
			if (breed.equals("sheepdog") || breed.equals("terrier")) {
				for (String subBreed : subBreeds) {
//					fetch completable futures
					if (breed.equals("terrier")) {
						CompletableFuture<Void> future = CompletableFuture
								.supplyAsync(() -> getAllSubBreedImages(breed, subBreed)).thenAccept(response -> {
									List<String> images = response;
									formattedMessage.put(breed + "-" + subBreed, images.toArray(new String[0]));
								});

						futures.add(future);
					} else {
						formattedMessage.put(breed + "-" + subBreed, new String[] {});
					}
				}
			} else {
				// For other breeds, keep the original structure
				formattedMessage.put(breed, subBreeds);
			}
		}
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join();

		return formattedMessage;
	}

	public List<String> returnOddImages(List<String> images, String breed) {
		// Check if the breed is "shiba"
		if ("shiba".equalsIgnoreCase(breed)) {
			if (images.size() % 2 == 0 && !images.isEmpty()) {
				images.remove(images.size() - 1);
			}
		}
		return images;
	}

	private LinkedHashMap<String, String[]> fallbackGetAllBreeds(Throwable throwable) {
		logger.error("Error occurred in getAllBreeds method: {}", throwable.getMessage(), throwable);
		LinkedHashMap<String, String[]> fallbackResponse = new LinkedHashMap<>();
		return fallbackResponse;
	}

	private List<String> fallbackGetAllSubBreeds(String breedName, Throwable throwable) {
		logger.error("Error occurred in getAllSubBreeds method for breed {}: {}", breedName, throwable.getMessage(),
				throwable);
		return new ArrayList<>();
	}

	private List<String> fallbackGetAllBreedImages(String breedName, Throwable throwable) {
		logger.error("Error occurred in getAllBreedImages method for breed {}: {}", breedName, throwable.getMessage(),
				throwable);
		return new ArrayList<>();
	}

	private List<String> fallbackGetAllSubBreedImages(String breedName, String subBreedName, Throwable throwable) {
		logger.error("Error occurred in getAllSubBreedImages method for breed {} and sub-breed {}: {}", breedName,
				subBreedName, throwable.getMessage(), throwable);
		return new ArrayList<>();
	}
}
