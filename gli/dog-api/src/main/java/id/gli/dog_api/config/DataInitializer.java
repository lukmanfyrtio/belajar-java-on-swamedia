package id.gli.dog_api.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import id.gli.dog_api.client.DogCeoClient;
import jakarta.annotation.PostConstruct;

@Component
public class DataInitializer {

	// Singleton bean, only one instance will be created and used across the application
	@Autowired
	private DogCeoClient dogCeoClient;

	@PostConstruct
	public void init() {
		System.out.println("Initializing data source from Dog API...");
		dogCeoClient.fetchAndSaveBreeds();
	}
}
