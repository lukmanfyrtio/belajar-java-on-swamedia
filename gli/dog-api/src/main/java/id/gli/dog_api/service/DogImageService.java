package id.gli.dog_api.service;

import java.util.List;
import java.util.Optional;

import id.gli.dog_api.dto.DogImageRequest;
import id.gli.dog_api.model.DogImage;

public interface DogImageService {
	List<DogImage> getAllDogImages();

	Optional<DogImage> getDogImageById(Long id);

	DogImage createDogImage(DogImageRequest dogImage, String subBreedName);

	DogImage updateDogImage(Long id, DogImageRequest updatedDogImage);

	void deleteDogImage(Long id);
}
