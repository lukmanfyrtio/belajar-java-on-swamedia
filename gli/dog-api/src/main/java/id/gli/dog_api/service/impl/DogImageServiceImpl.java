package id.gli.dog_api.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.gli.dog_api.dto.DogImageRequest;
import id.gli.dog_api.model.DogImage;
import id.gli.dog_api.model.SubBreed;
import id.gli.dog_api.repository.DogImageRepository;
import id.gli.dog_api.repository.DogSubBreedRepository;
import id.gli.dog_api.service.DogImageService;
import id.gli.dog_api.utils.ResponseUtils;

@Service
public class DogImageServiceImpl implements DogImageService {

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	private DogImageRepository dogImageRepository;

	// Singleton bean, only one instance will be created and used across the
	// application
	@Autowired
	private DogSubBreedRepository dogSubBreedRepository;

	@Override
	public List<DogImage> getAllDogImages() {
		return dogImageRepository.findAll();
	}

	@Override
	public Optional<DogImage> getDogImageById(Long id) {
		return dogImageRepository.findById(id);
	}

	@Override
	public DogImage createDogImage(DogImageRequest dogImageRequest, String subBreedName) {
		Optional<SubBreed> subBreed = dogSubBreedRepository.findByName(subBreedName);
		if (subBreed.isEmpty()) {
			throw new RuntimeException("Sub Breed not found with name: " + subBreedName);
		}
		DogImage dogImage = new DogImage();
		dogImage.setSubBreed(subBreed.get());
		BeanUtils.copyProperties(dogImageRequest, dogImage, ResponseUtils.getNullPropertyNames(dogImageRequest));
		return dogImageRepository.save(dogImage);
	}

	@Override
	public DogImage updateDogImage(Long id, DogImageRequest updatedDogImage) {
		return dogImageRepository.findById(id).map(dogImage -> {
			BeanUtils.copyProperties(updatedDogImage, dogImage, ResponseUtils.getNullPropertyNames(updatedDogImage));
			return dogImageRepository.save(dogImage);
		}).orElseThrow(() -> new RuntimeException("Dog Image not found with id: " + id));
	}

	@Override
	public void deleteDogImage(Long id) {
		dogImageRepository.deleteById(id);
	}

}
