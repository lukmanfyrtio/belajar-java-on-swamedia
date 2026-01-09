package id.gli.dog_api.service;

import java.util.List;
import java.util.Optional;

import id.gli.dog_api.dto.DogSubBreedRequest;
import id.gli.dog_api.model.SubBreed;

public interface DogSubBreedService {
	List<SubBreed> getAllSubBreeds();

	Optional<SubBreed> getSubBreedById(Long id);

	SubBreed createSubBreed(DogSubBreedRequest subBreed,String breadName);

	SubBreed updateSubBreed(Long id, DogSubBreedRequest updatedSubBreed);

	void deleteSubBreed(Long id);
}
