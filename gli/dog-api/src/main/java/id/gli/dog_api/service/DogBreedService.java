package id.gli.dog_api.service;

import java.util.List;
import java.util.Optional;

import id.gli.dog_api.dto.DogBreedRequest;
import id.gli.dog_api.model.DogBreed;

public interface DogBreedService {
	List<DogBreed> getAllBreeds();

	Optional<DogBreed> getBreedById(Long id);

	DogBreed createBreed(DogBreedRequest breed);

	DogBreed updateBreed(Long id, DogBreedRequest updatedBreed);

	void deleteBreed(Long id);
}
